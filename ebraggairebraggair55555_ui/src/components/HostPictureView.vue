<template> 


    <div>
        <div class="row card-container">
            <div class="col host-card" v-for="host in hosts" :key="host.hostId">
                <div class="host-info">
                
                         <div class="host-image">
                            <img :src="require('@/assets/a01.png')" alt="Host image" class="host-img" />
                        </div>

        		<div class="host-name"><a :href="'#host/' +  host.hostId"  target="_blank" class="host-link">{{ host.name }}</a></div>
		  	        		<div class="host-detail">{{ host.contactInformation }}</div>
	        		<div class="host-detail">{{ host.joinedDate }}</div>
	  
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
        hosts: Array,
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

.host-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.host-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.host-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.host-info {
    margin-top: 0px;
}

.host-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.host-details p {
    margin-top: 0px;
    text-align: left;
}

.host-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.host-image {
	height: 200px;

}

.host-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
