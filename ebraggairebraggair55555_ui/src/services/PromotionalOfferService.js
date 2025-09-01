import http from "../http-common"; 

class PromotionalOfferService {
  getAllPromotionalOffers(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/promotionalOffer/promotionalOffers`, searchDTO);
  }
 

  get(promotionalOfferId) {
    return this.getRequest(`/promotionalOffer/${promotionalOfferId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/promotionalOffer?field=${matchData}`, null);
  }

  addPromotionalOffer(data) {
    return http.post("/promotionalOffer/addPromotionalOffer", data);
  }

  update(data) {
  	return http.post("/promotionalOffer/updatePromotionalOffer", data);
  }
  
  uploadImage(data,promotionalOfferId) {
  	return http.postForm("/promotionalOffer/uploadImage/"+promotionalOfferId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PromotionalOfferService();
