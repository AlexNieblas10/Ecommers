<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <h1>Gestión de Usuarios</h1>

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
                    <th>Nombre</th>
                    <th>Email</th>
                    <th>Rol</th>
                    <th>Estado</th>
                    <th>Fecha Registro</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="usuario" items="${usuarios}">
                    <tr>
                        <td>${usuario.nombre}</td>
                        <td>${usuario.email}</td>
                        <td>${usuario.rol}</td>
                        <td>${usuario.estado}</td>
                        <td><fmt:formatDate value="${usuario.fechaRegistro}" pattern="dd/MM/yyyy"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/admin/usuarios" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="cambiarEstado">
                                <input type="hidden" name="id" value="${usuario.idUsuario}">
                                <c:choose>
                                    <c:when test="${usuario.estado == 'ACTIVO'}">
                                        <input type="hidden" name="estado" value="BLOQUEADO">
                                        <button type="submit">Bloquear</button>
                                    </c:when>
                                    <c:otherwise>
                                        <input type="hidden" name="estado" value="ACTIVO">
                                        <button type="submit" style="background-color: #90ee90;">Activar</button>
                                    </c:otherwise>
                                </c:choose>
                            </form>

                            <c:if test="${usuario.rol != 'ADMIN'}">
                                <form action="${pageContext.request.contextPath}/admin/usuarios" method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="eliminar">
                                    <input type="hidden" name="id" value="${usuario.idUsuario}">
                                    <button type="submit" onclick="return confirm('¿Está seguro de eliminar este usuario?')">
                                        Eliminar
                                    </button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty usuarios}">
                    <tr>
                        <td colspan="6" style="text-align:center;">No hay usuarios registrados</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
