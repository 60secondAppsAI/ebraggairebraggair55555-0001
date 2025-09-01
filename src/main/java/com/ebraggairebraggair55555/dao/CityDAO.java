package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.City;





public interface CityDAO extends GenericDAO<City, Integer> {
  
	List<City> findAll();
	






}


