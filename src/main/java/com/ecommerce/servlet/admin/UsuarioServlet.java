package com.ecommerce.servlet.admin;

import com.ecommerce.bo.UsuarioBO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.EstadoUsuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/usuarios")
public class UsuarioServlet extends HttpServlet {

    private UsuarioBO usuarioBO;

    @Override
    public void init() throws ServletException {
        this.usuarioBO = new UsuarioBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Usuario> usuarios = usuarioBO.listarTodos();
            request.setAttribute("usuarios", usuarios);
            request.setAttribute("pageTitle", "Gestión de Usuarios");
            request.getRequestDispatcher("/WEB-INF/jsp/admin/usuarios.jsp").forward(request, response);

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/admin/usuarios.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("cambiarEstado".equals(action)) {
                String idStr = request.getParameter("id");
                String estadoStr = request.getParameter("estado");

                int id = Integer.parseInt(idStr);
                EstadoUsuario estado = EstadoUsuario.valueOf(estadoStr);

                usuarioBO.cambiarEstado(id, estado);

                response.sendRedirect(request.getContextPath() + "/admin/usuarios?mensaje=Estado actualizado exitosamente");

            } else if ("eliminar".equals(action)) {
                String idStr = request.getParameter("id");
                int id = Integer.parseInt(idStr);

                usuarioBO.eliminarUsuario(id);

                response.sendRedirect(request.getContextPath() + "/admin/usuarios?mensaje=Usuario eliminado exitosamente");

            } else {
                doGet(request, response);
            }

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}
