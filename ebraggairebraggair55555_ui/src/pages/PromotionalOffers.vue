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
            <promotionalOffer-table
            v-if="promotionalOffers && promotionalOffers.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:promotionalOffers="promotionalOffers"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-promotional-offers="getAllPromotionalOffers"
             >

            </promotionalOffer-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PromotionalOfferTable from "@/components/PromotionalOfferTable";
import PromotionalOfferService from "../services/PromotionalOfferService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PromotionalOfferTable,
  },
  data() {
    return {
      promotionalOffers: [],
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
    async getAllPromotionalOffers(sortBy='promotionalOfferId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PromotionalOfferService.getAllPromotionalOffers(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.promotionalOffers.length) {
					this.promotionalOffers = response.data.promotionalOffers;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching promotionalOffers:", error);
        }
        
      } catch (error) {
        console.error("Error fetching promotionalOffer details:", error);
      }
    },
  },
  mounted() {
    this.getAllPromotionalOffers();
  },
  created() {
    this.$root.$on('searchQueryForPromotionalOffersChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPromotionalOffers();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPromotionalOffers('promotionalOfferId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
