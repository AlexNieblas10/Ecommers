package com.ecommerce.dao.impl;

import com.ecommerce.dao.interfaces.IResenaDAO;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Resena;
import com.ecommerce.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResenaDAOImpl implements IResenaDAO {

    @Override
    public Resena findById(int id) throws DAOException {
        String sql = "SELECT r.*, u.nombre as nombre_usuario, p.nombre as nombre_producto FROM resenas r " +
                "JOIN usuarios u ON r.id_usuario = u.id_usuario " +
                "JOIN productos p ON r.id_producto = p.id_producto WHERE r.id_resena = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToResena(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar reseña por ID", e);
        }
    }

    @Override
    public List<Resena> findAll() throws DAOException {
        String sql = "SELECT r.*, u.nombre as nombre_usuario, p.nombre as nombre_producto FROM resenas r " +
                "JOIN usuarios u ON r.id_usuario = u.id_usuario " +
                "JOIN productos p ON r.id_producto = p.id_producto ORDER BY r.fecha_creacion DESC";
        List<Resena> resenas = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                resenas.add(mapResultSetToResena(rs));
            }
            return resenas;

        } catch (SQLException e) {
            throw new DAOException("Error al listar reseñas", e);
        }
    }

    @Override
    public List<Resena> findByProducto(int idProducto) throws DAOException {
        String sql = "SELECT r.*, u.nombre as nombre_usuario, p.nombre as nombre_producto FROM resenas r " +
                "JOIN usuarios u ON r.id_usuario = u.id_usuario " +
                "JOIN productos p ON r.id_producto = p.id_producto WHERE r.id_producto = ? ORDER BY r.fecha_creacion DESC";
        List<Resena> resenas = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProducto);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                resenas.add(mapResultSetToResena(rs));
            }
            return resenas;

        } catch (SQLException e) {
            throw new DAOException("Error al listar reseñas por producto", e);
        }
    }

    @Override
    public void save(Resena resena) throws DAOException {
        String sql = "INSERT INTO resenas (id_usuario, id_producto, calificacion, comentario) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, resena.getIdUsuario());
            stmt.setInt(2, resena.getIdProducto());
            stmt.setInt(3, resena.getCalificacion());
            stmt.setString(4, resena.getComentario());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                resena.setIdResena(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("Error al guardar reseña", e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM resenas WHERE id_resena = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al eliminar reseña", e);
        }
    }

    @Override
    public int countAll() throws DAOException {
        String sql = "SELECT COUNT(*) FROM resenas";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new DAOException("Error al contar reseñas", e);
        }
    }

    private Resena mapResultSetToResena(ResultSet rs) throws SQLException {
        Resena resena = new Resena();
        resena.setIdResena(rs.getInt("id_resena"));
        resena.setIdUsuario(rs.getInt("id_usuario"));
        resena.setIdProducto(rs.getInt("id_producto"));
        resena.setCalificacion(rs.getInt("calificacion"));
        resena.setComentario(rs.getString("comentario"));
        resena.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        resena.setNombreUsuario(rs.getString("nombre_usuario"));
        resena.setNombreProducto(rs.getString("nombre_producto"));
        return resena;
    }
}
