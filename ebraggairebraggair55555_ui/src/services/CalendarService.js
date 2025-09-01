import http from "../http-common"; 

class CalendarService {
  getAllCalendars(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/calendar/calendars`, searchDTO);
  }
 

  get(calendarId) {
    return this.getRequest(`/calendar/${calendarId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/calendar?field=${matchData}`, null);
  }

  addCalendar(data) {
    return http.post("/calendar/addCalendar", data);
  }

  update(data) {
  	return http.post("/calendar/updateCalendar", data);
  }
  
  uploadImage(data,calendarId) {
  	return http.postForm("/calendar/uploadImage/"+calendarId, data);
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

export default new CalendarService();
