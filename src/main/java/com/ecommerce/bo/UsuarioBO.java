package com.ecommerce.bo;

import com.ecommerce.dao.impl.UsuarioDAOImpl;
import com.ecommerce.dao.interfaces.IUsuarioDAO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.EstadoUsuario;

import java.util.List;

public class UsuarioBO {

    private IUsuarioDAO usuarioDAO;

    public UsuarioBO() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    public List<Usuario> listarTodos() throws BusinessException {
        try {
            return usuarioDAO.findAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener lista de usuarios", e);
        }
    }

    public void cambiarEstado(int id, EstadoUsuario nuevoEstado) throws BusinessException {
        if (nuevoEstado == null) {
            throw new BusinessException("El estado es obligatorio");
        }

        try {
            Usuario usuario = usuarioDAO.findById(id);
            if (usuario == null) {
                throw new BusinessException("Usuario no encontrado");
            }

            usuarioDAO.updateEstado(id, nuevoEstado);

        } catch (DAOException e) {
            throw new BusinessException("Error al cambiar estado del usuario", e);
        }
    }

    public void eliminarUsuario(int id) throws BusinessException {
        try {
            Usuario usuario = usuarioDAO.findById(id);
            if (usuario == null) {
                throw new BusinessException("Usuario no encontrado");
            }

            usuarioDAO.delete(id);

        } catch (DAOException e) {
            throw new BusinessException("Error al eliminar usuario", e);
        }
    }
}
