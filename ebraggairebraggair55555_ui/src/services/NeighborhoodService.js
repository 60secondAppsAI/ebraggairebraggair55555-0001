import http from "../http-common"; 

class NeighborhoodService {
  getAllNeighborhoods(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/neighborhood/neighborhoods`, searchDTO);
  }
 

  get(neighborhoodId) {
    return this.getRequest(`/neighborhood/${neighborhoodId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/neighborhood?field=${matchData}`, null);
  }

  addNeighborhood(data) {
    return http.post("/neighborhood/addNeighborhood", data);
  }

  update(data) {
  	return http.post("/neighborhood/updateNeighborhood", data);
  }
  
  uploadImage(data,neighborhoodId) {
  	return http.postForm("/neighborhood/uploadImage/"+neighborhoodId, data);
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

export default new NeighborhoodService();
