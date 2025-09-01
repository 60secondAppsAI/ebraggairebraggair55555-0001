<template> 


    <div>
        <div class="row card-container">
            <div class="col supportTicket-card" v-for="supportTicket in supportTickets" :key="supportTicket.supportTicketId">
                <div class="supportTicket-info">
                
                         <div class="supportTicket-image">
                            <img :src="require('@/assets/a01.png')" alt="SupportTicket image" class="supportTicket-img" />
                        </div>

        		<div class="supportTicket-name"><a :href="'#supportTicket/' +  supportTicket.supportTicketId"  target="_blank" class="supportTicket-link">{{ supportTicket.issueDescription }}</a></div>
		  	        		<div class="supportTicket-detail">{{ supportTicket.raisedDate }}</div>
	  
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
        supportTickets: Array,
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

.supportTicket-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.supportTicket-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.supportTicket-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.supportTicket-info {
    margin-top: 0px;
}

.supportTicket-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.supportTicket-details p {
    margin-top: 0px;
    text-align: left;
}

.supportTicket-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.supportTicket-image {
	height: 200px;

}

.supportTicket-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
