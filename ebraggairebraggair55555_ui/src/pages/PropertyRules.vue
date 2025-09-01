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
            <propertyRule-table
            v-if="propertyRules && propertyRules.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:propertyRules="propertyRules"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-property-rules="getAllPropertyRules"
             >

            </propertyRule-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PropertyRuleTable from "@/components/PropertyRuleTable";
import PropertyRuleService from "../services/PropertyRuleService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PropertyRuleTable,
  },
  data() {
    return {
      propertyRules: [],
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
    async getAllPropertyRules(sortBy='propertyRuleId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PropertyRuleService.getAllPropertyRules(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.propertyRules.length) {
					this.propertyRules = response.data.propertyRules;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching propertyRules:", error);
        }
        
      } catch (error) {
        console.error("Error fetching propertyRule details:", error);
      }
    },
  },
  mounted() {
    this.getAllPropertyRules();
  },
  created() {
    this.$root.$on('searchQueryForPropertyRulesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPropertyRules();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPropertyRules('propertyRuleId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
