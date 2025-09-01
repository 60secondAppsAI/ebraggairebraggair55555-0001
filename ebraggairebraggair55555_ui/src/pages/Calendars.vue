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
            <calendar-table
            v-if="calendars && calendars.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:calendars="calendars"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-calendars="getAllCalendars"
             >

            </calendar-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import CalendarTable from "@/components/CalendarTable";
import CalendarService from "../services/CalendarService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    CalendarTable,
  },
  data() {
    return {
      calendars: [],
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
    async getAllCalendars(sortBy='calendarId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await CalendarService.getAllCalendars(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.calendars.length) {
					this.calendars = response.data.calendars;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching calendars:", error);
        }
        
      } catch (error) {
        console.error("Error fetching calendar details:", error);
      }
    },
  },
  mounted() {
    this.getAllCalendars();
  },
  created() {
    this.$root.$on('searchQueryForCalendarsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllCalendars();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllCalendars('calendarId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
