package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Calendar;





public interface CalendarDAO extends GenericDAO<Calendar, Integer> {
  
	List<Calendar> findAll();
	






}


