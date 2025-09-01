<template> 


    <div>
        <div class="row card-container">
            <div class="col promotionalOffer-card" v-for="promotionalOffer in promotionalOffers" :key="promotionalOffer.promotionalOfferId">
                <div class="promotionalOffer-info">
                
                         <div class="promotionalOffer-image">
                            <img :src="require('@/assets/a01.png')" alt="PromotionalOffer image" class="promotionalOffer-img" />
                        </div>

        		<div class="promotionalOffer-name"><a :href="'#promotionalOffer/' +  promotionalOffer.promotionalOfferId"  target="_blank" class="promotionalOffer-link">{{ promotionalOffer.description }}</a></div>
		  	        		<div class="promotionalOffer-detail">{{ promotionalOffer.validUntil }}</div>
	  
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
        promotionalOffers: Array,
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

.promotionalOffer-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.promotionalOffer-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.promotionalOffer-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.promotionalOffer-info {
    margin-top: 0px;
}

.promotionalOffer-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.promotionalOffer-details p {
    margin-top: 0px;
    text-align: left;
}

.promotionalOffer-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.promotionalOffer-image {
	height: 200px;

}

.promotionalOffer-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
