package com.ecommerce.dao.impl;

import com.ecommerce.dao.interfaces.IPedidoDAO;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Pedido;
import com.ecommerce.model.enums.EstadoPedido;
import com.ecommerce.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOImpl implements IPedidoDAO {

    @Override
    public Pedido findById(int id) throws DAOException {
        String sql = "SELECT p.*, u.nombre as nombre_usuario FROM pedidos p " +
                "JOIN usuarios u ON p.id_usuario = u.id_usuario WHERE p.id_pedido = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToPedido(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new DAOException("Error al buscar pedido por ID", e);
        }
    }

    @Override
    public List<Pedido> findAll() throws DAOException {
        String sql = "SELECT p.*, u.nombre as nombre_usuario FROM pedidos p " +
                "JOIN usuarios u ON p.id_usuario = u.id_usuario ORDER BY p.fecha_pedido DESC";
        List<Pedido> pedidos = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                pedidos.add(mapResultSetToPedido(rs));
            }
            return pedidos;

        } catch (SQLException e) {
            throw new DAOException("Error al listar pedidos", e);
        }
    }

    @Override
    public List<Pedido> findByUsuario(int idUsuario) throws DAOException {
        String sql = "SELECT p.*, u.nombre as nombre_usuario FROM pedidos p " +
                "JOIN usuarios u ON p.id_usuario = u.id_usuario WHERE p.id_usuario = ? ORDER BY p.fecha_pedido DESC";
        List<Pedido> pedidos = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                pedidos.add(mapResultSetToPedido(rs));
            }
            return pedidos;

        } catch (SQLException e) {
            throw new DAOException("Error al listar pedidos por usuario", e);
        }
    }

    @Override
    public void save(Pedido pedido) throws DAOException {
        String sql = "INSERT INTO pedidos (id_usuario, numero_pedido, estado, total, direccion_envio, metodo_pago) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, pedido.getIdUsuario());
            stmt.setString(2, pedido.getNumeroPedido());
            stmt.setString(3, pedido.getEstado().name());
            stmt.setBigDecimal(4, pedido.getTotal());
            stmt.setString(5, pedido.getDireccionEnvio());
            stmt.setString(6, pedido.getMetodoPago());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                pedido.setIdPedido(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new DAOException("Error al guardar pedido", e);
        }
    }

    @Override
    public void updateEstado(int id, EstadoPedido estado) throws DAOException {
        String sql = "UPDATE pedidos SET estado = ? WHERE id_pedido = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.name());
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DAOException("Error al actualizar estado del pedido", e);
        }
    }

    @Override
    public int countByEstado(EstadoPedido estado) throws DAOException {
        String sql = "SELECT COUNT(*) FROM pedidos WHERE estado = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.name());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new DAOException("Error al contar pedidos por estado", e);
        }
    }

    @Override
    public int countAll() throws DAOException {
        String sql = "SELECT COUNT(*) FROM pedidos";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new DAOException("Error al contar pedidos", e);
        }
    }

    private Pedido mapResultSetToPedido(ResultSet rs) throws SQLException {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(rs.getInt("id_pedido"));
        pedido.setIdUsuario(rs.getInt("id_usuario"));
        pedido.setNumeroPedido(rs.getString("numero_pedido"));
        pedido.setEstado(EstadoPedido.valueOf(rs.getString("estado")));
        pedido.setTotal(rs.getBigDecimal("total"));
        pedido.setDireccionEnvio(rs.getString("direccion_envio"));
        pedido.setMetodoPago(rs.getString("metodo_pago"));
        pedido.setFechaPedido(rs.getTimestamp("fecha_pedido"));
        pedido.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        pedido.setNombreUsuario(rs.getString("nombre_usuario"));
        return pedido;
    }
}
