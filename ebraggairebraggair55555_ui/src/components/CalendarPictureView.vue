<template> 


    <div>
        <div class="row card-container">
            <div class="col calendar-card" v-for="calendar in calendars" :key="calendar.calendarId">
                <div class="calendar-info">
                
                         <div class="calendar-image">
                            <img :src="require('@/assets/a01.png')" alt="Calendar image" class="calendar-img" />
                        </div>

        		<div class="calendar-name"><a :href="'#calendar/' +  calendar.calendarId"  target="_blank" class="calendar-link">{{ calendar.date }}</a></div>
		  	        		<div class="calendar-detail">{{ calendar.availability }}</div>
	  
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
        calendars: Array,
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

.calendar-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.calendar-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.calendar-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.calendar-info {
    margin-top: 0px;
}

.calendar-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.calendar-details p {
    margin-top: 0px;
    text-align: left;
}

.calendar-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.calendar-image {
	height: 200px;

}

.calendar-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
