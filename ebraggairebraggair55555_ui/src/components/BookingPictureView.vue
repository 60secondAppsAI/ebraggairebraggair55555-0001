<template> 


    <div>
        <div class="row card-container">
            <div class="col booking-card" v-for="booking in bookings" :key="booking.bookingId">
                <div class="booking-info">
                
                         <div class="booking-image">
                            <img :src="require('@/assets/a01.png')" alt="Booking image" class="booking-img" />
                        </div>

        		<div class="booking-name"><a :href="'#booking/' +  booking.bookingId"  target="_blank" class="booking-link">{{ booking.checkInDate }}</a></div>
		  	        		<div class="booking-detail">{{ booking.checkOutDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        bookings: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.booking-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.booking-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.booking-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.booking-info {
    margin-top: 0px;
}

.booking-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.booking-details p {
    margin-top: 0px;
    text-align: left;
}

.booking-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.booking-image {
	height: 200px;

}

.booking-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
