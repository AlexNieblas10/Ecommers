package com.ecommerce.servlet.admin;

import com.ecommerce.bo.ProductoBO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/admin/productos")
public class ProductoServlet extends HttpServlet {

    private ProductoBO productoBO;

    @Override
    public void init() throws ServletException {
        this.productoBO = new ProductoBO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "crear":
                    mostrarFormularioCrear(request, response);
                    break;
                case "editar":
                    mostrarFormularioEditar(request, response);
                    break;
                default:
                    listarProductos(request, response);
            }
        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            listarProductos(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            switch (action) {
                case "crear":
                    crearProducto(request, response);
                    break;
                case "editar":
                    actualizarProducto(request, response);
                    break;
                case "eliminar":
                    eliminarProducto(request, response);
                    break;
                default:
                    listarProductos(request, response);
            }
        } catch (BusinessException e) {
            if ("crear".equals(action) || "editar".equals(action)) {
                Producto producto = extraerProductoDeRequest(request);
                request.setAttribute("producto", producto);
                request.setAttribute("error", e.getMessage());
                request.setAttribute("accion", action);
                request.getRequestDispatcher("/WEB-INF/jsp/admin/producto-form.jsp").forward(request, response);
            } else {
                request.setAttribute("error", e.getMessage());
                listarProductos(request, response);
            }
        }
    }

    private void listarProductos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Producto> productos = productoBO.listarTodos();
            request.setAttribute("productos", productos);
            request.setAttribute("pageTitle", "Gestión de Productos");
            request.getRequestDispatcher("/WEB-INF/jsp/admin/productos.jsp").forward(request, response);
        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/admin/productos.jsp").forward(request, response);
        }
    }

    private void mostrarFormularioCrear(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("pageTitle", "Crear Producto");
        request.setAttribute("accion", "crear");
        request.getRequestDispatcher("/WEB-INF/jsp/admin/producto-form.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, BusinessException {

        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);

        Producto producto = productoBO.obtenerPorId(id);
        request.setAttribute("producto", producto);
        request.setAttribute("pageTitle", "Editar Producto");
        request.setAttribute("accion", "editar");
        request.getRequestDispatcher("/WEB-INF/jsp/admin/producto-form.jsp").forward(request, response);
    }

    private void crearProducto(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, BusinessException {

        Producto producto = extraerProductoDeRequest(request);
        productoBO.crearProducto(producto);

        response.sendRedirect(request.getContextPath() + "/admin/productos?mensaje=Producto creado exitosamente");
    }

    private void actualizarProducto(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, BusinessException {

        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);

        Producto producto = extraerProductoDeRequest(request);
        producto.setIdProducto(id);

        productoBO.actualizarProducto(producto);

        response.sendRedirect(request.getContextPath() + "/admin/productos?mensaje=Producto actualizado exitosamente");
    }

    private void eliminarProducto(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, BusinessException {

        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);

        productoBO.eliminarProducto(id);

        response.sendRedirect(request.getContextPath() + "/admin/productos?mensaje=Producto eliminado exitosamente");
    }

    private Producto extraerProductoDeRequest(HttpServletRequest request) {
        Producto producto = new Producto();
        producto.setNombre(request.getParameter("nombre"));
        producto.setDescripcion(request.getParameter("descripcion"));
        producto.setPrecio(new BigDecimal(request.getParameter("precio")));
        producto.setStock(Integer.parseInt(request.getParameter("stock")));
        producto.setImagenUrl(request.getParameter("imagenUrl"));
        return producto;
    }
}
