<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyAmenity-card" v-for="propertyAmenity in propertyAmenitys" :key="propertyAmenity.propertyAmenityId">
                <div class="propertyAmenity-info">
                
                         <div class="propertyAmenity-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyAmenity image" class="propertyAmenity-img" />
                        </div>

  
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
        propertyAmenitys: Array,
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

.propertyAmenity-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyAmenity-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyAmenity-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyAmenity-info {
    margin-top: 0px;
}

.propertyAmenity-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyAmenity-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyAmenity-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyAmenity-image {
	height: 200px;

}

.propertyAmenity-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
