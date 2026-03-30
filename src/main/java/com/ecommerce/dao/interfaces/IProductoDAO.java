package com.ecommerce.dao.interfaces;

import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Producto;

import java.util.List;

public interface IProductoDAO {
    Producto findById(int id) throws DAOException;
    Producto findByNombre(String nombre) throws DAOException;
    List<Producto> findAll() throws DAOException;
    void save(Producto producto) throws DAOException;
    void update(Producto producto) throws DAOException;
    void delete(int id) throws DAOException;
}
