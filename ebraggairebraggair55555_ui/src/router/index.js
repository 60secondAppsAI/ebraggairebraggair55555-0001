import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Propertys from  '@/pages/Propertys.vue';
import PropertyDetail from  '@/pages/PropertyDetail.vue';
import Hosts from  '@/pages/Hosts.vue';
import HostDetail from  '@/pages/HostDetail.vue';
import Guests from  '@/pages/Guests.vue';
import GuestDetail from  '@/pages/GuestDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import PropertyAmenitys from  '@/pages/PropertyAmenitys.vue';
import PropertyAmenityDetail from  '@/pages/PropertyAmenityDetail.vue';
import Images from  '@/pages/Images.vue';
import ImageDetail from  '@/pages/ImageDetail.vue';
import Citys from  '@/pages/Citys.vue';
import CityDetail from  '@/pages/CityDetail.vue';
import HostReviews from  '@/pages/HostReviews.vue';
import HostReviewDetail from  '@/pages/HostReviewDetail.vue';
import BookingHistorys from  '@/pages/BookingHistorys.vue';
import BookingHistoryDetail from  '@/pages/BookingHistoryDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import SupportTickets from  '@/pages/SupportTickets.vue';
import SupportTicketDetail from  '@/pages/SupportTicketDetail.vue';
import PropertyRules from  '@/pages/PropertyRules.vue';
import PropertyRuleDetail from  '@/pages/PropertyRuleDetail.vue';
import Neighborhoods from  '@/pages/Neighborhoods.vue';
import NeighborhoodDetail from  '@/pages/NeighborhoodDetail.vue';
import Calendars from  '@/pages/Calendars.vue';
import CalendarDetail from  '@/pages/CalendarDetail.vue';
import Wishlists from  '@/pages/Wishlists.vue';
import WishlistDetail from  '@/pages/WishlistDetail.vue';
import PromotionalOffers from  '@/pages/PromotionalOffers.vue';
import PromotionalOfferDetail from  '@/pages/PromotionalOfferDetail.vue';
import UserProfiles from  '@/pages/UserProfiles.vue';
import UserProfileDetail from  '@/pages/UserProfileDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/propertys',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/propertys',
		name: 'Propertys',
		layout: DefaultLayout,
		component: Propertys,
	},
	{
	    path: '/property/:propertyId', 
	    name: 'PropertyDetail',
		layout: DefaultLayout,
	    component: PropertyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hosts',
		name: 'Hosts',
		layout: DefaultLayout,
		component: Hosts,
	},
	{
	    path: '/host/:hostId', 
	    name: 'HostDetail',
		layout: DefaultLayout,
	    component: HostDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/guests',
		name: 'Guests',
		layout: DefaultLayout,
		component: Guests,
	},
	{
	    path: '/guest/:guestId', 
	    name: 'GuestDetail',
		layout: DefaultLayout,
	    component: GuestDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyAmenitys',
		name: 'PropertyAmenitys',
		layout: DefaultLayout,
		component: PropertyAmenitys,
	},
	{
	    path: '/propertyAmenity/:propertyAmenityId', 
	    name: 'PropertyAmenityDetail',
		layout: DefaultLayout,
	    component: PropertyAmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/images',
		name: 'Images',
		layout: DefaultLayout,
		component: Images,
	},
	{
	    path: '/image/:imageId', 
	    name: 'ImageDetail',
		layout: DefaultLayout,
	    component: ImageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/citys',
		name: 'Citys',
		layout: DefaultLayout,
		component: Citys,
	},
	{
	    path: '/city/:cityId', 
	    name: 'CityDetail',
		layout: DefaultLayout,
	    component: CityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hostReviews',
		name: 'HostReviews',
		layout: DefaultLayout,
		component: HostReviews,
	},
	{
	    path: '/hostReview/:hostReviewId', 
	    name: 'HostReviewDetail',
		layout: DefaultLayout,
	    component: HostReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookingHistorys',
		name: 'BookingHistorys',
		layout: DefaultLayout,
		component: BookingHistorys,
	},
	{
	    path: '/bookingHistory/:bookingHistoryId', 
	    name: 'BookingHistoryDetail',
		layout: DefaultLayout,
	    component: BookingHistoryDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/supportTickets',
		name: 'SupportTickets',
		layout: DefaultLayout,
		component: SupportTickets,
	},
	{
	    path: '/supportTicket/:supportTicketId', 
	    name: 'SupportTicketDetail',
		layout: DefaultLayout,
	    component: SupportTicketDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyRules',
		name: 'PropertyRules',
		layout: DefaultLayout,
		component: PropertyRules,
	},
	{
	    path: '/propertyRule/:propertyRuleId', 
	    name: 'PropertyRuleDetail',
		layout: DefaultLayout,
	    component: PropertyRuleDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/neighborhoods',
		name: 'Neighborhoods',
		layout: DefaultLayout,
		component: Neighborhoods,
	},
	{
	    path: '/neighborhood/:neighborhoodId', 
	    name: 'NeighborhoodDetail',
		layout: DefaultLayout,
	    component: NeighborhoodDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/calendars',
		name: 'Calendars',
		layout: DefaultLayout,
		component: Calendars,
	},
	{
	    path: '/calendar/:calendarId', 
	    name: 'CalendarDetail',
		layout: DefaultLayout,
	    component: CalendarDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/wishlists',
		name: 'Wishlists',
		layout: DefaultLayout,
		component: Wishlists,
	},
	{
	    path: '/wishlist/:wishlistId', 
	    name: 'WishlistDetail',
		layout: DefaultLayout,
	    component: WishlistDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/promotionalOffers',
		name: 'PromotionalOffers',
		layout: DefaultLayout,
		component: PromotionalOffers,
	},
	{
	    path: '/promotionalOffer/:promotionalOfferId', 
	    name: 'PromotionalOfferDetail',
		layout: DefaultLayout,
	    component: PromotionalOfferDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/userProfiles',
		name: 'UserProfiles',
		layout: DefaultLayout,
		component: UserProfiles,
	},
	{
	    path: '/userProfile/:userProfileId', 
	    name: 'UserProfileDetail',
		layout: DefaultLayout,
	    component: UserProfileDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
