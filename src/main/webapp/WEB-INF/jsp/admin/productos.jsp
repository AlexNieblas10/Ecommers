<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
            <h1 style="margin: 0;">Catálogo de Productos Administrador</h1>
            <button onclick="location.href='${pageContext.request.contextPath}/admin/productos?action=crear'"
                    style="background-color: #90ee90; padding: 10px 20px; cursor: pointer;">
                + Crear Producto
            </button>
        </div>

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
                    <th>Nombre del Producto</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="producto" items="${productos}">
                    <tr>
                        <td>${producto.nombre}</td>
                        <td><fmt:formatNumber value="${producto.precio}" type="currency" currencySymbol="$"/></td>
                        <td>${producto.stock}</td>
                        <td>
                            <button onclick="location.href='${pageContext.request.contextPath}/admin/productos?action=editar&id=${producto.idProducto}'">
                                Editar
                            </button>
                            <form action="${pageContext.request.contextPath}/admin/productos" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="eliminar">
                                <input type="hidden" name="id" value="${producto.idProducto}">
                                <button type="submit" onclick="return confirm('¿Está seguro de eliminar este producto?')">
                                    Eliminar
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty productos}">
                    <tr>
                        <td colspan="4" style="text-align:center;">No hay productos registrados</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
