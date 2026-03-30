package com.ecommerce.bo;

import com.ecommerce.dao.impl.ProductoDAOImpl;
import com.ecommerce.dao.interfaces.IProductoDAO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Producto;

import java.math.BigDecimal;
import java.util.List;

public class ProductoBO {

    private IProductoDAO productoDAO;

    public ProductoBO() {
        this.productoDAO = new ProductoDAOImpl();
    }

    public List<Producto> listarTodos() throws BusinessException {
        try {
            return productoDAO.findAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener lista de productos", e);
        }
    }

    public Producto obtenerPorId(int id) throws BusinessException {
        try {
            Producto producto = productoDAO.findById(id);
            if (producto == null) {
                throw new BusinessException("Producto no encontrado");
            }
            return producto;
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener producto", e);
        }
    }

    public void crearProducto(Producto producto) throws BusinessException {
        validarProducto(producto);

        try {
            Producto existente = productoDAO.findByNombre(producto.getNombre());
            if (existente != null) {
                throw new BusinessException("Ya existe un producto con ese nombre");
            }

            producto.setActivo(true);
            productoDAO.save(producto);

        } catch (DAOException e) {
            throw new BusinessException("Error al crear producto", e);
        }
    }

    public void actualizarProducto(Producto producto) throws BusinessException {
        validarProducto(producto);

        try {
            Producto existente = productoDAO.findById(producto.getIdProducto());
            if (existente == null) {
                throw new BusinessException("Producto no encontrado");
            }

            Producto duplicado = productoDAO.findByNombre(producto.getNombre());
            if (duplicado != null && duplicado.getIdProducto() != producto.getIdProducto()) {
                throw new BusinessException("Ya existe otro producto con ese nombre");
            }

            productoDAO.update(producto);

        } catch (DAOException e) {
            throw new BusinessException("Error al actualizar producto", e);
        }
    }

    public void eliminarProducto(int id) throws BusinessException {
        try {
            Producto producto = productoDAO.findById(id);
            if (producto == null) {
                throw new BusinessException("Producto no encontrado");
            }

            productoDAO.delete(id);

        } catch (DAOException e) {
            if (e.getMessage().contains("constraint") || e.getMessage().contains("foreign key")) {
                throw new BusinessException("No se puede eliminar el producto porque está en pedidos");
            }
            throw new BusinessException("Error al eliminar producto", e);
        }
    }

    public int contarProductos() throws BusinessException {
        try {
            return productoDAO.findAll().size();
        } catch (DAOException e) {
            throw new BusinessException("Error al contar productos", e);
        }
    }

    private void validarProducto(Producto producto) throws BusinessException {
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new BusinessException("El nombre del producto es obligatorio");
        }

        if (producto.getNombre().length() > 200) {
            throw new BusinessException("El nombre no puede exceder 200 caracteres");
        }

        if (producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("El precio debe ser mayor a cero");
        }

        if (producto.getStock() < 0) {
            throw new BusinessException("El stock no puede ser negativo");
        }
    }
}
