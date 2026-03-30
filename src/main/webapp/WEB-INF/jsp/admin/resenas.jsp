<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <h1>Gestión de Reseñas</h1>

        <c:if test="${not empty param.mensaje}">
            <div style="background-color: #d4edda; color: #155724; padding: 10px; margin-bottom: 20px;">
                ${param.mensaje}
            </div>
        </c:if>

        <c:if test="${not empty error}">
            <div style="background-color: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px;">
                ${error}
            </div>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>Producto</th>
                    <th>Usuario</th>
                    <th>Calificación</th>
                    <th>Comentario</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="resena" items="${resenas}">
                    <tr>
                        <td>${resena.nombreProducto}</td>
                        <td>${resena.nombreUsuario}</td>
                        <td>
                            <c:forEach begin="1" end="${resena.calificacion}">★</c:forEach>
                            <c:forEach begin="1" end="${5 - resena.calificacion}">☆</c:forEach>
                        </td>
                        <td style="max-width: 300px;">${resena.comentario}</td>
                        <td><fmt:formatDate value="${resena.fechaCreacion}" pattern="dd/MM/yyyy"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/admin/resenas" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="eliminar">
                                <input type="hidden" name="id" value="${resena.idResena}">
                                <button type="submit" onclick="return confirm('¿Está seguro de eliminar esta reseña?')">
                                    Eliminar
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty resenas}">
                    <tr>
                        <td colspan="6" style="text-align:center;">No hay reseñas registradas</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
