package com.ecommerce.servlet.admin;

import com.ecommerce.bo.AuthenticationBO;
import com.ecommerce.exception.AuthenticationException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.RolUsuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/login")
public class LoginServlet extends HttpServlet {

    private AuthenticationBO authenticationBO;

    @Override
    public void init() throws ServletException {
        this.authenticationBO = new AuthenticationBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("usuario") != null) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        request.setAttribute("pageTitle", "Iniciar Sesión - Administrador");
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Usuario usuario = authenticationBO.authenticate(email, password);

            if (usuario.getRol() != RolUsuario.ADMIN) {
                throw new AuthenticationException("Acceso denegado: Se requieren privilegios de administrador");
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", usuario);
            session.setAttribute("usuarioId", usuario.getIdUsuario());
            session.setAttribute("usuarioRol", usuario.getRol());
            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(request.getContextPath() + "/admin/dashboard");

        } catch (AuthenticationException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("email", email);
            request.setAttribute("pageTitle", "Iniciar Sesión - Administrador");
            request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
        }
    }
}
