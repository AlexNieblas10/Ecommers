<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div class="top-bar">
    <nav>
        <c:if test="${not empty usuario}">
            <span>${usuario.nombre}</span> |
            <a href="${pageContext.request.contextPath}/admin/logout">Cerrar Sesión</a>
        </c:if>
    </nav>
</div>
