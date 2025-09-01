<template> 


    <div>
        <div class="row card-container">
            <div class="col city-card" v-for="city in citys" :key="city.cityId">
                <div class="city-info">
                
                         <div class="city-image">
                            <img :src="require('@/assets/a01.png')" alt="City image" class="city-img" />
                        </div>

        		<div class="city-name"><a :href="'#city/' +  city.cityId"  target="_blank" class="city-link">{{ city.name }}</a></div>
		  	        		<div class="city-detail">{{ city.country }}</div>
	  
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
        citys: Array,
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

.city-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.city-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.city-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.city-info {
    margin-top: 0px;
}

.city-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.city-details p {
    margin-top: 0px;
    text-align: left;
}

.city-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.city-image {
	height: 200px;

}

.city-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
