package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.PropertyRule;





public interface PropertyRuleDAO extends GenericDAO<PropertyRule, Integer> {
  
	List<PropertyRule> findAll();
	






}


