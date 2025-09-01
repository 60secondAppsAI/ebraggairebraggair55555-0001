package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.UserProfile;





public interface UserProfileDAO extends GenericDAO<UserProfile, Integer> {
  
	List<UserProfile> findAll();
	






}


