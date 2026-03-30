package com.ecommerce.dao.impl;

import com.ecommerce.dao.interfaces.IUsuarioDAO;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.EstadoUsuario;
import com.ecommerce.model.enums.RolUsuario;
import com.ecommerce.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements IUsuarioDAO {

    @Override
    public Usuario findById(int id) throws DAOException {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUsuario(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar usuario por ID", e);
        }
    }

    @Override
    public Usuario findByEmail(String email) throws DAOException {
        String sql = "SELECT * FROM usuarios WHERE email = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUsuario(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar usuario por email", e);
        }
    }

    @Override
    public List<Usuario> findAll() throws DAOException {
        String sql = "SELECT * FROM usuarios ORDER BY fecha_registro DESC";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                usuarios.add(mapResultSetToUsuario(rs));
            }
            return usuarios;

        } catch (SQLException e) {
            throw new DAOException("Error al listar usuarios", e);
        }
    }

    @Override
    public void save(Usuario usuario) throws DAOException {
        String sql = "INSERT INTO usuarios (nombre, email, password_hash, rol, estado, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getPasswordHash());
            stmt.setString(4, usuario.getRol().name());
            stmt.setString(5, usuario.getEstado().name());
            stmt.setString(6, usuario.getTelefono());
            stmt.setString(7, usuario.getDireccion());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                usuario.setIdUsuario(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("Error al guardar usuario", e);
        }
    }

    @Override
    public void update(Usuario usuario) throws DAOException {
        String sql = "UPDATE usuarios SET nombre = ?, email = ?, rol = ?, estado = ?, telefono = ?, direccion = ? WHERE id_usuario = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getRol().name());
            stmt.setString(4, usuario.getEstado().name());
            stmt.setString(5, usuario.getTelefono());
            stmt.setString(6, usuario.getDireccion());
            stmt.setInt(7, usuario.getIdUsuario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al actualizar usuario", e);
        }
    }

    @Override
    public void updateEstado(int id, EstadoUsuario estado) throws DAOException {
        String sql = "UPDATE usuarios SET estado = ? WHERE id_usuario = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.name());
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al actualizar estado del usuario", e);
        }
    }

    @Override
    public void updateUltimoAcceso(int id) throws DAOException {
        String sql = "UPDATE usuarios SET ultimo_acceso = CURRENT_TIMESTAMP WHERE id_usuario = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al actualizar último acceso", e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al eliminar usuario", e);
        }
    }

    private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("id_usuario"));
        usuario.setNombre(rs.getString("nombre"));
        usuario.setEmail(rs.getString("email"));
        usuario.setPasswordHash(rs.getString("password_hash"));
        usuario.setRol(RolUsuario.valueOf(rs.getString("rol")));
        usuario.setEstado(EstadoUsuario.valueOf(rs.getString("estado")));
        usuario.setTelefono(rs.getString("telefono"));
        usuario.setDireccion(rs.getString("direccion"));
        usuario.setFechaRegistro(rs.getTimestamp("fecha_registro"));
        usuario.setUltimoAcceso(rs.getTimestamp("ultimo_acceso"));
        return usuario;
    }
}
