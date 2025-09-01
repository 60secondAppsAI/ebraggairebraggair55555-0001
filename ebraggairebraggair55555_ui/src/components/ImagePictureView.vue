<template> 


    <div>
        <div class="row card-container">
            <div class="col image-card" v-for="image in images" :key="image.imageId">
                <div class="image-info">
                
                         <div class="image-image">
                            <img :src="require('@/assets/a01.png')" alt="Image image" class="image-img" />
                        </div>

        		<div class="image-name"><a :href="'#image/' +  image.imageId"  target="_blank" class="image-link">{{ image.url }}</a></div>
		  	        		<div class="image-detail">{{ image.description }}</div>
	  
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
        images: Array,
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

.image-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.image-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.image-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.image-info {
    margin-top: 0px;
}

.image-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.image-details p {
    margin-top: 0px;
    text-align: left;
}

.image-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.image-image {
	height: 200px;

}

.image-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
