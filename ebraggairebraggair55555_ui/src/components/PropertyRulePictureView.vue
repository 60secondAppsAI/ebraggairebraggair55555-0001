<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyRule-card" v-for="propertyRule in propertyRules" :key="propertyRule.propertyRuleId">
                <div class="propertyRule-info">
                
                         <div class="propertyRule-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyRule image" class="propertyRule-img" />
                        </div>

        		<div class="propertyRule-name"><a :href="'#propertyRule/' +  propertyRule.propertyRuleId"  target="_blank" class="propertyRule-link">{{ propertyRule.ruleDescription }}</a></div>
		  	  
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
        propertyRules: Array,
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

.propertyRule-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyRule-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyRule-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyRule-info {
    margin-top: 0px;
}

.propertyRule-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyRule-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyRule-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyRule-image {
	height: 200px;

}

.propertyRule-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
