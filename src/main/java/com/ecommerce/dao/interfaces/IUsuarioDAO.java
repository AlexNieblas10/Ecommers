package com.ecommerce.dao.interfaces;

import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.EstadoUsuario;

import java.util.List;

public interface IUsuarioDAO {
    Usuario findById(int id) throws DAOException;
    Usuario findByEmail(String email) throws DAOException;
    List<Usuario> findAll() throws DAOException;
    void save(Usuario usuario) throws DAOException;
    void update(Usuario usuario) throws DAOException;
    void updateEstado(int id, EstadoUsuario estado) throws DAOException;
    void updateUltimoAcceso(int id) throws DAOException;
    void delete(int id) throws DAOException;
}
