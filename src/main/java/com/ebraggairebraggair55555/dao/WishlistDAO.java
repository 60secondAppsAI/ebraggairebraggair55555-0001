package com.ebraggairebraggair55555.dao;

import java.util.List;

import com.ebraggairebraggair55555.dao.GenericDAO;
import com.ebraggairebraggair55555.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


