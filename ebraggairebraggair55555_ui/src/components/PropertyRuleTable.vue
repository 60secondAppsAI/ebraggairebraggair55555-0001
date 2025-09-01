
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Property Rules</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalPropertyRules = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalPropertyRules">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add PropertyRule</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="PropertyRuleId" type="text" placeholder="Enter PropertyRuleId" v-model="propertyRuleToAdd.propertyRuleId"></base-input>
  <base-input label="RuleDescription" type="text" placeholder="Enter RuleDescription" v-model="propertyRuleToAdd.ruleDescription"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">PropertyRules</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="propertyRules" :row-key="record => record.PropertyRuleId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="propertyRuleId" slot-scope="dataIndex">
	              	<router-link  :to="`/propertyRule/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <PropertyRulePictureView :propertyRules="propertyRules" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import PropertyRuleService from "../services/PropertyRuleService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import PropertyRulePictureView from './PropertyRulePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const propertyRulesColumns = [
  "propertyRuleId",
  "propertyRuleId"
]

export default {
  props: {
    propertyRules: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    PropertyRulePictureView
  },

  data() {
    return {
      modalPropertyRules: false,
        isTableView: false,

      columns: [
        {
          title: 'Property Rule Id',
		dataIndex: 'propertyRuleId',
          visible: true,
          scopedSlots: { customRender: 'propertyRuleId' },
          sorter: true
          //sorter: (a, b) => a.propertyRuleId - b.propertyRuleId,
          //sorter: (a, b) => a.propertyRuleId.localeCompare(b.propertyRuleId),
        },
        {
          title: 'Rule Description',
		dataIndex: 'ruleDescription',
          visible: true,
          scopedSlots: { customRender: 'ruleDescription' },
          sorter: true
          //sorter: (a, b) => a.ruleDescription - b.ruleDescription,
          //sorter: (a, b) => a.ruleDescription.localeCompare(b.ruleDescription),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} propertyRules`,
			},

			propertyRules: [],
			propertyRuleToAdd: {},

			propertyRulesTable: {
				columns: [...propertyRulesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'propertyRuleId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForPropertyRulesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderPropertyRulesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let propertyRulesTableData = [];
			for (let i = 0; i < this.propertyRules.length; i++) {
				propertyRulesTableData.push({
					id: i,
					propertyRuleId: this.propertyRules[i].propertyRuleId,
					propertyRuleId: this.propertyRules[i].propertyRuleId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-property-rules', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToPropertyAmenityDetail(id) {
	      this.$router.push({ name: 'PropertyAmenityDetail', params: { propertyAmenityId: id.toString() }})
	    },
	    routingToImageDetail(id) {
	      this.$router.push({ name: 'ImageDetail', params: { imageId: id.toString() }})
	    },
	    routingToCityDetail(id) {
	      this.$router.push({ name: 'CityDetail', params: { cityId: id.toString() }})
	    },
	    routingToHostReviewDetail(id) {
	      this.$router.push({ name: 'HostReviewDetail', params: { hostReviewId: id.toString() }})
	    },
	    routingToBookingHistoryDetail(id) {
	      this.$router.push({ name: 'BookingHistoryDetail', params: { bookingHistoryId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToPropertyRuleDetail(id) {
	      this.$router.push({ name: 'PropertyRuleDetail', params: { propertyRuleId: id.toString() }})
	    },
	    routingToNeighborhoodDetail(id) {
	      this.$router.push({ name: 'NeighborhoodDetail', params: { neighborhoodId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToPromotionalOfferDetail(id) {
	      this.$router.push({ name: 'PromotionalOfferDetail', params: { promotionalOfferId: id.toString() }})
	    },
	    routingToUserProfileDetail(id) {
	      this.$router.push({ name: 'UserProfileDetail', params: { userProfileId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalPropertyRules = false;
	
	      const currentDate = new Date().getTime();
	      this.propertyRuleToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.propertyRuleToAdd);
	      console.log(jsonData);
	      
	      const res = await PropertyRuleService.addPropertyRule(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderPropertyRulesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.propertyRule-link {
	color: #11ba81;
}

</style>
