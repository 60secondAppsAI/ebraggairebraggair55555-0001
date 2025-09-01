
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">User Profiles</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalUserProfiles = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalUserProfiles">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add UserProfile</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="UserProfileId" type="text" placeholder="Enter UserProfileId" v-model="userProfileToAdd.userProfileId"></base-input>
  <base-input label="Biography" type="text" placeholder="Enter Biography" v-model="userProfileToAdd.biography"></base-input>
  <base-input label="ProfilePictureUrl" type="text" placeholder="Enter ProfilePictureUrl" v-model="userProfileToAdd.profilePictureUrl"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">UserProfiles</span>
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
            <a-table :columns="columnsBound" :data-source="userProfiles" :row-key="record => record.UserProfileId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="userProfileId" slot-scope="dataIndex">
	              	<router-link  :to="`/userProfile/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <UserProfilePictureView :userProfiles="userProfiles" />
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
import UserProfileService from "../services/UserProfileService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import UserProfilePictureView from './UserProfilePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const userProfilesColumns = [
  "userProfileId",
  "userProfileId"
]

export default {
  props: {
    userProfiles: {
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
    UserProfilePictureView
  },

  data() {
    return {
      modalUserProfiles: false,
        isTableView: false,

      columns: [
        {
          title: 'User Profile Id',
		dataIndex: 'userProfileId',
          visible: true,
          scopedSlots: { customRender: 'userProfileId' },
          sorter: true
          //sorter: (a, b) => a.userProfileId - b.userProfileId,
          //sorter: (a, b) => a.userProfileId.localeCompare(b.userProfileId),
        },
        {
          title: 'Biography',
		dataIndex: 'biography',
          visible: true,
          scopedSlots: { customRender: 'biography' },
          sorter: true
          //sorter: (a, b) => a.biography - b.biography,
          //sorter: (a, b) => a.biography.localeCompare(b.biography),
        },
        {
          title: 'Profile Picture Url',
		dataIndex: 'profilePictureUrl',
          visible: true,
          scopedSlots: { customRender: 'profilePictureUrl' },
          sorter: true
          //sorter: (a, b) => a.profilePictureUrl - b.profilePictureUrl,
          //sorter: (a, b) => a.profilePictureUrl.localeCompare(b.profilePictureUrl),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} userProfiles`,
			},

			userProfiles: [],
			userProfileToAdd: {},

			userProfilesTable: {
				columns: [...userProfilesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'userProfileId',           // Column to sort by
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
			this.$root.$emit('searchQueryForUserProfilesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderUserProfilesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let userProfilesTableData = [];
			for (let i = 0; i < this.userProfiles.length; i++) {
				userProfilesTableData.push({
					id: i,
					userProfileId: this.userProfiles[i].userProfileId,
					userProfileId: this.userProfiles[i].userProfileId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-user-profiles', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalUserProfiles = false;
	
	      const currentDate = new Date().getTime();
	      this.userProfileToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.userProfileToAdd);
	      console.log(jsonData);
	      
	      const res = await UserProfileService.addUserProfile(jsonData);
	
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
	    this.renderUserProfilesTable();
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

.userProfile-link {
	color: #11ba81;
}

</style>
