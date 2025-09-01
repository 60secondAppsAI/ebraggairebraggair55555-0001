<template> 


    <div>
        <div class="row card-container">
            <div class="col amenity-card" v-for="amenity in amenitys" :key="amenity.amenityId">
                <div class="amenity-info">
                
                         <div class="amenity-image">
                            <img :src="require('@/assets/a01.png')" alt="Amenity image" class="amenity-img" />
                        </div>

        		<div class="amenity-name"><a :href="'#amenity/' +  amenity.amenityId"  target="_blank" class="amenity-link">{{ amenity.name }}</a></div>
		  	        		<div class="amenity-detail">{{ amenity.description }}</div>
	  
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
        amenitys: Array,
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

.amenity-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.amenity-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.amenity-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.amenity-info {
    margin-top: 0px;
}

.amenity-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.amenity-details p {
    margin-top: 0px;
    text-align: left;
}

.amenity-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.amenity-image {
	height: 200px;

}

.amenity-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
