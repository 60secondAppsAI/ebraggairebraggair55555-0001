<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <neighborhood-table
            v-if="neighborhoods && neighborhoods.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:neighborhoods="neighborhoods"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-neighborhoods="getAllNeighborhoods"
             >

            </neighborhood-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import NeighborhoodTable from "@/components/NeighborhoodTable";
import NeighborhoodService from "../services/NeighborhoodService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    NeighborhoodTable,
  },
  data() {
    return {
      neighborhoods: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllNeighborhoods(sortBy='neighborhoodId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await NeighborhoodService.getAllNeighborhoods(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.neighborhoods.length) {
					this.neighborhoods = response.data.neighborhoods;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching neighborhoods:", error);
        }
        
      } catch (error) {
        console.error("Error fetching neighborhood details:", error);
      }
    },
  },
  mounted() {
    this.getAllNeighborhoods();
  },
  created() {
    this.$root.$on('searchQueryForNeighborhoodsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllNeighborhoods();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllNeighborhoods('neighborhoodId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
