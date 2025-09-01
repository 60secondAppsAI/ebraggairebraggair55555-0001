package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Amenity;





public interface AmenityDAO extends GenericDAO<Amenity, Integer> {
  
	List<Amenity> findAll();
	






}


