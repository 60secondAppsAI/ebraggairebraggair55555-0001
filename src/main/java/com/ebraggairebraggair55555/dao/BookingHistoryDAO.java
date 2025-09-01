package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.BookingHistory;





public interface BookingHistoryDAO extends GenericDAO<BookingHistory, Integer> {
  
	List<BookingHistory> findAll();
	






}


