<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <div class="main-content">
        <h1>Panel de Administración</h1>

        <c:if test="${not empty error}">
            <div style="background-color: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px;">
                ${error}
            </div>
        </c:if>

        <div style="display: grid; grid-template-columns: repeat(2, 1fr); gap: 20px; margin-top: 30px;">
            <div class="info-box">
                <h3>Productos</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalProductos}</p>
                <a href="${pageContext.request.contextPath}/admin/productos">Ver productos</a>
            </div>

            <div class="info-box">
                <h3>Pedidos</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalPedidos}</p>
                <a href="${pageContext.request.contextPath}/admin/pedidos">Ver pedidos</a>
            </div>

            <div class="info-box">
                <h3>Pedidos Pendientes</h3>
                <p style="font-size: 36px; margin: 10px 0; color: #ff9800;">${pedidosPendientes}</p>
                <a href="${pageContext.request.contextPath}/admin/pedidos">Ver pedidos</a>
            </div>

            <div class="info-box">
                <h3>Reseñas</h3>
                <p style="font-size: 36px; margin: 10px 0;">${totalResenas}</p>
                <a href="${pageContext.request.contextPath}/admin/resenas">Ver reseñas</a>
            </div>
        </div>

        <div style="margin-top: 40px;">
            <h2>Módulos de Administración</h2>
            <ul style="list-style: none; padding: 0;">
                <li style="margin: 10px 0;"><a href="${pageContext.request.contextPath}/admin/productos" style="font-size: 18px;">Gestión de Productos</a></li>
                <li style="margin: 10px 0;"><a href="${pageContext.request.contextPath}/admin/pedidos" style="font-size: 18px;">Gestión de Pedidos</a></li>
                <li style="margin: 10px 0;"><a href="${pageContext.request.contextPath}/admin/resenas" style="font-size: 18px;">Gestión de Reseñas</a></li>
                <li style="margin: 10px 0;"><a href="${pageContext.request.contextPath}/admin/usuarios" style="font-size: 18px;">Gestión de Usuarios</a></li>
            </ul>
        </div>
    </div>

    <%@ include file="../common/footer.jsp" %>
</div>
