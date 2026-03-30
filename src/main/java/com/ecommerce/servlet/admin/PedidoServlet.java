package com.ecommerce.servlet.admin;

import com.ecommerce.bo.PedidoBO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.model.Pedido;
import com.ecommerce.model.enums.EstadoPedido;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/pedidos")
public class PedidoServlet extends HttpServlet {

    private PedidoBO pedidoBO;

    @Override
    public void init() throws ServletException {
        this.pedidoBO = new PedidoBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Pedido> pedidos = pedidoBO.listarTodos();
            request.setAttribute("pedidos", pedidos);
            request.setAttribute("pageTitle", "Gestión de Pedidos");
            request.getRequestDispatcher("/WEB-INF/jsp/admin/pedidos.jsp").forward(request, response);

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/admin/pedidos.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("actualizarEstado".equals(action)) {
                String idStr = request.getParameter("id");
                String estadoStr = request.getParameter("estado");

                int id = Integer.parseInt(idStr);
                EstadoPedido estado = EstadoPedido.valueOf(estadoStr);

                pedidoBO.actualizarEstado(id, estado);

                response.sendRedirect(request.getContextPath() + "/admin/pedidos?mensaje=Estado actualizado exitosamente");
            } else {
                doGet(request, response);
            }

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}
