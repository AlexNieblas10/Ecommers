<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <h1><c:if test="${accion == 'crear'}">Crear Nuevo</c:if><c:if test="${accion == 'editar'}">Editar</c:if> Producto</h1>

        <c:if test="${not empty error}">
            <div style="background-color: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px;">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/admin/productos" method="post">
            <input type="hidden" name="action" value="${accion}">
            <c:if test="${accion == 'editar'}">
                <input type="hidden" name="id" value="${producto.idProducto}">
            </c:if>

            <div class="form-group">
                <label for="nombre">Nombre del Producto:</label>
                <input type="text" id="nombre" name="nombre" value="${producto.nombre}" required>
            </div>

            <div class="form-group">
                <label for="descripcion">Descripción:</label>
                <textarea id="descripcion" name="descripcion" rows="4">${producto.descripcion}</textarea>
            </div>

            <div class="form-group">
                <label for="precio">Precio:</label>
                <input type="number" id="precio" name="precio" step="0.01" min="0.01" value="${producto.precio}" required>
            </div>

            <div class="form-group">
                <label for="stock">Stock:</label>
                <input type="number" id="stock" name="stock" min="0" value="${producto.stock}" required>
            </div>

            <div class="form-group">
                <label for="imagenUrl">URL de Imagen:</label>
                <input type="text" id="imagenUrl" name="imagenUrl" value="${producto.imagenUrl}">
            </div>

            <div style="display: flex; gap: 10px; margin-top: 20px;">
                <button type="submit" style="background-color: #90ee90; padding: 10px 20px;">
                    <c:if test="${accion == 'crear'}">Crear Producto</c:if>
                    <c:if test="${accion == 'editar'}">Guardar Cambios</c:if>
                </button>
                <button type="button" onclick="location.href='${pageContext.request.contextPath}/admin/productos'">
                    Cancelar
                </button>
            </div>
        </form>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
