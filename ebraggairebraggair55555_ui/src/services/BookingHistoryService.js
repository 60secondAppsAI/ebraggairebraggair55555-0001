import http from "../http-common"; 

class BookingHistoryService {
  getAllBookingHistorys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/bookingHistory/bookingHistorys`, searchDTO);
  }
 

  get(bookingHistoryId) {
    return this.getRequest(`/bookingHistory/${bookingHistoryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/bookingHistory?field=${matchData}`, null);
  }

  addBookingHistory(data) {
    return http.post("/bookingHistory/addBookingHistory", data);
  }

  update(data) {
  	return http.post("/bookingHistory/updateBookingHistory", data);
  }
  
  uploadImage(data,bookingHistoryId) {
  	return http.postForm("/bookingHistory/uploadImage/"+bookingHistoryId, data);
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

export default new BookingHistoryService();
