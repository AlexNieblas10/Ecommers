package com.ecommerce.filter;

import com.ecommerce.model.Usuario;
import com.ecommerce.model.enums.RolUsuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebFilter(filterName = "AuthenticationFilter", urlPatterns = "/admin/*")
public class AuthenticationFilter implements Filter {

    private static final List<String> PUBLIC_URLS = Arrays.asList("/admin/login");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        String path = requestURI.substring(contextPath.length());

        if (isPublicURL(path)) {
            chain.doFilter(request, response);
            return;
        }

        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuario") : null;

        if (usuario == null) {
            httpResponse.sendRedirect(contextPath + "/admin/login");
            return;
        }

        if (usuario.getRol() != RolUsuario.ADMIN) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Acceso denegado: Se requieren privilegios de administrador");
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isPublicURL(String path) {
        return PUBLIC_URLS.stream().anyMatch(path::startsWith);
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void destroy() {
    }
}
