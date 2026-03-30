package com.ecommerce.dao.interfaces;

import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Resena;

import java.util.List;

public interface IResenaDAO {
    Resena findById(int id) throws DAOException;
    List<Resena> findAll() throws DAOException;
    List<Resena> findByProducto(int idProducto) throws DAOException;
    void save(Resena resena) throws DAOException;
    void delete(int id) throws DAOException;
    int countAll() throws DAOException;
}
