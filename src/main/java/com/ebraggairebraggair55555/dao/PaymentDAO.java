package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


