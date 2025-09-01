package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.HostReview;





public interface HostReviewDAO extends GenericDAO<HostReview, Integer> {
  
	List<HostReview> findAll();
	






}


