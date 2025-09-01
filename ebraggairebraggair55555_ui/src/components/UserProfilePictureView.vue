<template> 


    <div>
        <div class="row card-container">
            <div class="col userProfile-card" v-for="userProfile in userProfiles" :key="userProfile.userProfileId">
                <div class="userProfile-info">
                
                         <div class="userProfile-image">
                            <img :src="require('@/assets/a01.png')" alt="UserProfile image" class="userProfile-img" />
                        </div>

        		<div class="userProfile-name"><a :href="'#userProfile/' +  userProfile.userProfileId"  target="_blank" class="userProfile-link">{{ userProfile.biography }}</a></div>
		  	        		<div class="userProfile-detail">{{ userProfile.profilePictureUrl }}</div>
	  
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
        userProfiles: Array,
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

.userProfile-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.userProfile-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.userProfile-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.userProfile-info {
    margin-top: 0px;
}

.userProfile-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.userProfile-details p {
    margin-top: 0px;
    text-align: left;
}

.userProfile-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.userProfile-image {
	height: 200px;

}

.userProfile-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
