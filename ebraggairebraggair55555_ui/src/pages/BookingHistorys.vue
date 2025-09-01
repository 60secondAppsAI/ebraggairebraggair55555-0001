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
            <bookingHistory-table
            v-if="bookingHistorys && bookingHistorys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:bookingHistorys="bookingHistorys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-booking-historys="getAllBookingHistorys"
             >

            </bookingHistory-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BookingHistoryTable from "@/components/BookingHistoryTable";
import BookingHistoryService from "../services/BookingHistoryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BookingHistoryTable,
  },
  data() {
    return {
      bookingHistorys: [],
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
    async getAllBookingHistorys(sortBy='bookingHistoryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BookingHistoryService.getAllBookingHistorys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.bookingHistorys.length) {
					this.bookingHistorys = response.data.bookingHistorys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching bookingHistorys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching bookingHistory details:", error);
      }
    },
  },
  mounted() {
    this.getAllBookingHistorys();
  },
  created() {
    this.$root.$on('searchQueryForBookingHistorysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBookingHistorys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBookingHistorys('bookingHistoryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
