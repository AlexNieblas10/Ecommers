package com.ecommerce.bo;

import com.ecommerce.dao.impl.UsuarioDAOImpl;
import com.ecommerce.dao.interfaces.IUsuarioDAO;
import com.ecommerce.exception.AuthenticationException;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.EstadoUsuario;
import com.ecommerce.util.PasswordUtil;

public class AuthenticationBO {

    private IUsuarioDAO usuarioDAO;

    public AuthenticationBO() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    public Usuario authenticate(String email, String password) throws AuthenticationException {
        try {
            Usuario usuario = usuarioDAO.findByEmail(email);

            if (usuario == null) {
                throw new AuthenticationException("Email o contraseña incorrectos");
            }

            if (!PasswordUtil.checkPassword(password, usuario.getPasswordHash())) {
                throw new AuthenticationException("Email o contraseña incorrectos");
            }

            if (usuario.getEstado() != EstadoUsuario.ACTIVO) {
                throw new AuthenticationException("Usuario bloqueado o inactivo");
            }

            usuarioDAO.updateUltimoAcceso(usuario.getIdUsuario());

            return usuario;

        } catch (DAOException e) {
            throw new AuthenticationException("Error al autenticar usuario", e);
        }
    }
}
