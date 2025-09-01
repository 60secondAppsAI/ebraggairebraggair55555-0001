package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.PromotionalOffer;





public interface PromotionalOfferDAO extends GenericDAO<PromotionalOffer, Integer> {
  
	List<PromotionalOffer> findAll();
	






}


