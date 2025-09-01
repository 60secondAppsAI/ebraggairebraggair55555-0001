import http from "../http-common"; 

class PropertyRuleService {
  getAllPropertyRules(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/propertyRule/propertyRules`, searchDTO);
  }
 

  get(propertyRuleId) {
    return this.getRequest(`/propertyRule/${propertyRuleId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/propertyRule?field=${matchData}`, null);
  }

  addPropertyRule(data) {
    return http.post("/propertyRule/addPropertyRule", data);
  }

  update(data) {
  	return http.post("/propertyRule/updatePropertyRule", data);
  }
  
  uploadImage(data,propertyRuleId) {
  	return http.postForm("/propertyRule/uploadImage/"+propertyRuleId, data);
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

export default new PropertyRuleService();
