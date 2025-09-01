<template> 


    <div>
        <div class="row card-container">
            <div class="col property-card" v-for="property in propertys" :key="property.propertyId">
                <div class="property-info">
                
                         <div class="property-image">
                            <img :src="require('@/assets/a01.png')" alt="Property image" class="property-img" />
                        </div>

        		<div class="property-name"><a :href="'#property/' +  property.propertyId"  target="_blank" class="property-link">{{ property.name }}</a></div>
		  	        		<div class="property-detail">{{ property.description }}</div>
	        		<div class="property-detail">{{ property.address }}</div>
	  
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
        propertys: Array,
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

.property-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.property-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.property-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.property-info {
    margin-top: 0px;
}

.property-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.property-details p {
    margin-top: 0px;
    text-align: left;
}

.property-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.property-image {
	height: 200px;

}

.property-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
