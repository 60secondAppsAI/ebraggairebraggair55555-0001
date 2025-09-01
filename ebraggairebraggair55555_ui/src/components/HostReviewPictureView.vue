<template> 


    <div>
        <div class="row card-container">
            <div class="col hostReview-card" v-for="hostReview in hostReviews" :key="hostReview.hostReviewId">
                <div class="hostReview-info">
                
                         <div class="hostReview-image">
                            <img :src="require('@/assets/a01.png')" alt="HostReview image" class="hostReview-img" />
                        </div>

        		<div class="hostReview-name"><a :href="'#hostReview/' +  hostReview.hostReviewId"  target="_blank" class="hostReview-link">{{ hostReview.rating }}</a></div>
		  	        		<div class="hostReview-detail">{{ hostReview.comments }}</div>
	  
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
        hostReviews: Array,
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

.hostReview-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.hostReview-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.hostReview-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.hostReview-info {
    margin-top: 0px;
}

.hostReview-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.hostReview-details p {
    margin-top: 0px;
    text-align: left;
}

.hostReview-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.hostReview-image {
	height: 200px;

}

.hostReview-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
