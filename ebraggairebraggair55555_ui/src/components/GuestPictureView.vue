<template> 


    <div>
        <div class="row card-container">
            <div class="col guest-card" v-for="guest in guests" :key="guest.guestId">
                <div class="guest-info">
                
                         <div class="guest-image">
                            <img :src="require('@/assets/a01.png')" alt="Guest image" class="guest-img" />
                        </div>

        		<div class="guest-name"><a :href="'#guest/' +  guest.guestId"  target="_blank" class="guest-link">{{ guest.name }}</a></div>
		  	        		<div class="guest-detail">{{ guest.contactInformation }}</div>
	        		<div class="guest-detail">{{ guest.registeredDate }}</div>
	  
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
        guests: Array,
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

.guest-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.guest-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.guest-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.guest-info {
    margin-top: 0px;
}

.guest-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.guest-details p {
    margin-top: 0px;
    text-align: left;
}

.guest-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.guest-image {
	height: 200px;

}

.guest-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
