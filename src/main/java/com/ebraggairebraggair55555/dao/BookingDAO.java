package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Booking;





public interface BookingDAO extends GenericDAO<Booking, Integer> {
  
	List<Booking> findAll();
	






}


