package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.SupportTicket;





public interface SupportTicketDAO extends GenericDAO<SupportTicket, Integer> {
  
	List<SupportTicket> findAll();
	






}


