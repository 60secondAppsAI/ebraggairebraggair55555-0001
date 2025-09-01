package com.ebraggairebraggair55555.service;

import com.ebraggairebraggair55555.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}