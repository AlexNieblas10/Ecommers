package com.ecommerce.bo;

import com.ecommerce.dao.impl.PedidoDAOImpl;
import com.ecommerce.dao.interfaces.IPedidoDAO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Pedido;
import com.ecommerce.model.enums.EstadoPedido;

import java.util.List;

public class PedidoBO {

    private IPedidoDAO pedidoDAO;

    public PedidoBO() {
        this.pedidoDAO = new PedidoDAOImpl();
    }

    public List<Pedido> listarTodos() throws BusinessException {
        try {
            return pedidoDAO.findAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener lista de pedidos", e);
        }
    }

    public Pedido obtenerPorId(int id) throws BusinessException {
        try {
            Pedido pedido = pedidoDAO.findById(id);
            if (pedido == null) {
                throw new BusinessException("Pedido no encontrado");
            }
            return pedido;
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener pedido", e);
        }
    }

    public void actualizarEstado(int id, EstadoPedido nuevoEstado) throws BusinessException {
        if (nuevoEstado == null) {
            throw new BusinessException("El estado es obligatorio");
        }

        try {
            Pedido pedido = pedidoDAO.findById(id);
            if (pedido == null) {
                throw new BusinessException("Pedido no encontrado");
            }

            pedidoDAO.updateEstado(id, nuevoEstado);

        } catch (DAOException e) {
            throw new BusinessException("Error al actualizar estado del pedido", e);
        }
    }

    public int contarPedidos() throws BusinessException {
        try {
            return pedidoDAO.countAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al contar pedidos", e);
        }
    }

    public int contarPedidosPendientes() throws BusinessException {
        try {
            return pedidoDAO.countByEstado(EstadoPedido.PENDIENTE);
        } catch (DAOException e) {
            throw new BusinessException("Error al contar pedidos pendientes", e);
        }
    }
}
