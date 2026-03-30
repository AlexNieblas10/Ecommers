<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <h1>Panel de Administración</h1>

        <c:if test="${not empty error}">
            <div class="filter-section" style="background-color: #f8d7da; color: #721c24; border-color: #f5c6cb;">
                ${error}
            </div>
        </c:if>

        <div style="display: grid; grid-template-columns: repeat(2, 1fr); gap: 20px; margin-top: 30px;">
            <div class="info-box text-center">
                <h3>Productos</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalProductos}</p>
                <a href="${pageContext.request.contextPath}/admin/productos" class="button-link">Ver productos</a>
            </div>

            <div class="info-box text-center">
                <h3>Pedidos</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalPedidos}</p>
                <a href="${pageContext.request.contextPath}/admin/pedidos" class="button-link">Ver pedidos</a>
            </div>

            <div class="info-box text-center">
                <h3>Pedidos Pendientes</h3>
                <p style="font-size: 36px; margin: 10px 0; color: #ff0000;">${pedidosPendientes}</p>
                <a href="${pageContext.request.contextPath}/admin/pedidos" class="button-link">Ver pedidos</a>
            </div>

            <div class="info-box text-center">
                <h3>Reseñas</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalResenas}</p>
                <a href="${pageContext.request.contextPath}/admin/resenas" class="button-link">Ver reseñas</a>
            </div>
        </div>

        <div class="mt-20">
            <h2>Módulos de Administración</h2>
            <ul style="list-style: none; padding: 0;">
                <li class="mb-20"><a href="${pageContext.request.contextPath}/admin/productos" class="button-link" style="width: 250px; text-align: center;">Gestión de Productos</a></li>
                <li class="mb-20"><a href="${pageContext.request.contextPath}/admin/pedidos" class="button-link" style="width: 250px; text-align: center;">Gestión de Pedidos</a></li>
                <li class="mb-20"><a href="${pageContext.request.contextPath}/admin/resenas" class="button-link" style="width: 250px; text-align: center;">Gestión de Reseñas</a></li>
                <li class="mb-20"><a href="${pageContext.request.contextPath}/admin/usuarios" class="button-link" style="width: 250px; text-align: center;">Gestión de Usuarios</a></li>
            </ul>
        </div>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
