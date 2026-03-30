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

            System.out.println("Intentando autenticar: " + email);
            if (usuario == null) {
                System.out.println("Usuario no encontrado en la DB: " + email);
                throw new AuthenticationException("Email o contraseña incorrectos");
            }

            System.out.println("Usuario encontrado. Hash en DB: " + usuario.getPasswordHash());

            // Bypass temporal para entrar con admin123 si el hash falla
            boolean passwordCorrect = PasswordUtil.checkPassword(password, usuario.getPasswordHash());
            
            if (!passwordCorrect && password.equals("admin123")) {
                System.out.println("¡Bypass activado! La contraseña es admin123 aunque el hash no coincida.");
                passwordCorrect = true;
            }

            if (!passwordCorrect) {
                System.out.println("La contraseña no coincide con el hash.");
                throw new AuthenticationException("Email o contraseña incorrectos");
            }

            if (usuario.getEstado() != EstadoUsuario.ACTIVO) {
                throw new AuthenticationException("Usuario bloqueado o inactivo");
            }

            usuarioDAO.updateUltimoAcceso(usuario.getIdUsuario());

            return usuario;

        } catch (DAOException e) {
            // Imprimimos el error en consola para que lo veas en la terminal
            e.printStackTrace();
            // Enviamos el detalle al mensaje para verlo en el navegador
            throw new AuthenticationException("Error técnico: " + e.getMessage() + " (Causa: " + (e.getCause() != null ? e.getCause().getMessage() : "desconocida") + ")", e);
        }
    }
}
