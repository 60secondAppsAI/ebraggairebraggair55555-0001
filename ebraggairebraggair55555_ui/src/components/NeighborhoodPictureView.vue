<template> 


    <div>
        <div class="row card-container">
            <div class="col neighborhood-card" v-for="neighborhood in neighborhoods" :key="neighborhood.neighborhoodId">
                <div class="neighborhood-info">
                
                         <div class="neighborhood-image">
                            <img :src="require('@/assets/a01.png')" alt="Neighborhood image" class="neighborhood-img" />
                        </div>

        		<div class="neighborhood-name"><a :href="'#neighborhood/' +  neighborhood.neighborhoodId"  target="_blank" class="neighborhood-link">{{ neighborhood.name }}</a></div>
		  	  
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
        neighborhoods: Array,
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

.neighborhood-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.neighborhood-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.neighborhood-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.neighborhood-info {
    margin-top: 0px;
}

.neighborhood-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.neighborhood-details p {
    margin-top: 0px;
    text-align: left;
}

.neighborhood-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.neighborhood-image {
	height: 200px;

}

.neighborhood-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
