package com.ecommerce.dao.impl;

import com.ecommerce.dao.interfaces.IProductoDAO;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Producto;
import com.ecommerce.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    @Override
    public Producto findById(int id) throws DAOException {
        String sql = "SELECT * FROM productos WHERE id_producto = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToProducto(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar producto por ID", e);
        }
    }

    @Override
    public Producto findByNombre(String nombre) throws DAOException {
        String sql = "SELECT * FROM productos WHERE nombre = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToProducto(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar producto por nombre", e);
        }
    }

    @Override
    public List<Producto> findAll() throws DAOException {
        String sql = "SELECT * FROM productos ORDER BY fecha_creacion DESC";
        List<Producto> productos = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                productos.add(mapResultSetToProducto(rs));
            }
            return productos;

        } catch (SQLException e) {
            throw new DAOException("Error al listar productos", e);
        }
    }

    @Override
    public void save(Producto producto) throws DAOException {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, imagen_url, activo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setBigDecimal(3, producto.getPrecio());
            stmt.setInt(4, producto.getStock());
            stmt.setString(5, producto.getImagenUrl());
            stmt.setBoolean(6, producto.isActivo());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                producto.setIdProducto(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("Error al guardar producto", e);
        }
    }

    @Override
    public void update(Producto producto) throws DAOException {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio = ?, stock = ?, imagen_url = ?, activo = ? WHERE id_producto = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setBigDecimal(3, producto.getPrecio());
            stmt.setInt(4, producto.getStock());
            stmt.setString(5, producto.getImagenUrl());
            stmt.setBoolean(6, producto.isActivo());
            stmt.setInt(7, producto.getIdProducto());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al actualizar producto", e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM productos WHERE id_producto = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al eliminar producto", e);
        }
    }

    private Producto mapResultSetToProducto(ResultSet rs) throws SQLException {
        Producto producto = new Producto();
        producto.setIdProducto(rs.getInt("id_producto"));
        producto.setNombre(rs.getString("nombre"));
        producto.setDescripcion(rs.getString("descripcion"));
        producto.setPrecio(rs.getBigDecimal("precio"));
        producto.setStock(rs.getInt("stock"));
        producto.setImagenUrl(rs.getString("imagen_url"));
        producto.setActivo(rs.getBoolean("activo"));
        producto.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        producto.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        return producto;
    }
}
