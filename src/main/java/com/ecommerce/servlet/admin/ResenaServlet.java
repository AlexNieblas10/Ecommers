package com.ecommerce.servlet.admin;

import com.ecommerce.bo.ResenaBO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.model.Resena;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/resenas")
public class ResenaServlet extends HttpServlet {

    private ResenaBO resenaBO;

    @Override
    public void init() throws ServletException {
        this.resenaBO = new ResenaBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Resena> resenas = resenaBO.listarTodas();
            request.setAttribute("resenas", resenas);
            request.setAttribute("pageTitle", "Gestión de Reseñas");
            request.getRequestDispatcher("/WEB-INF/jsp/admin/resenas.jsp").forward(request, response);

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/admin/resenas.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("eliminar".equals(action)) {
                String idStr = request.getParameter("id");
                int id = Integer.parseInt(idStr);

                resenaBO.eliminarResena(id);

                response.sendRedirect(request.getContextPath() + "/admin/resenas?mensaje=Reseña eliminada exitosamente");
            } else {
                doGet(request, response);
            }

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}
