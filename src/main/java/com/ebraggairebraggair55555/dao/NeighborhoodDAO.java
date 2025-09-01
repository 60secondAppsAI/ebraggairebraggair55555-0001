package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Neighborhood;





public interface NeighborhoodDAO extends GenericDAO<Neighborhood, Integer> {
  
	List<Neighborhood> findAll();
	






}


