package com.ecommerce.servlet.admin;

import com.ecommerce.bo.PedidoBO;
import com.ecommerce.bo.ProductoBO;
import com.ecommerce.bo.ResenaBO;
import com.ecommerce.exception.BusinessException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/dashboard")
public class DashboardServlet extends HttpServlet {

    private ProductoBO productoBO;
    private PedidoBO pedidoBO;
    private ResenaBO resenaBO;

    @Override
    public void init() throws ServletException {
        this.productoBO = new ProductoBO();
        this.pedidoBO = new PedidoBO();
        this.resenaBO = new ResenaBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int totalProductos = productoBO.contarProductos();
            int totalPedidos = pedidoBO.contarPedidos();
            int pedidosPendientes = pedidoBO.contarPedidosPendientes();
            int totalResenas = resenaBO.contarResenas();

            request.setAttribute("totalProductos", totalProductos);
            request.setAttribute("totalPedidos", totalPedidos);
            request.setAttribute("pedidosPendientes", pedidosPendientes);
            request.setAttribute("totalResenas", totalResenas);
            request.setAttribute("pageTitle", "Panel de Administración");

            request.getRequestDispatcher("/WEB-INF/jsp/admin/dashboard.jsp").forward(request, response);

        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/admin/dashboard.jsp").forward(request, response);
        }
    }
}
