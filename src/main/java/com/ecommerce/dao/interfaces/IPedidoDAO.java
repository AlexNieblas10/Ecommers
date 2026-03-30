package com.ecommerce.dao.interfaces;

import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Pedido;
import com.ecommerce.model.enums.EstadoPedido;

import java.util.List;

public interface IPedidoDAO {
    Pedido findById(int id) throws DAOException;
    List<Pedido> findAll() throws DAOException;
    List<Pedido> findByUsuario(int idUsuario) throws DAOException;
    void save(Pedido pedido) throws DAOException;
    void updateEstado(int id, EstadoPedido estado) throws DAOException;
    int countByEstado(EstadoPedido estado) throws DAOException;
    int countAll() throws DAOException;
}
