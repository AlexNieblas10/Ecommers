<%@ page pageEncoding="UTF-8" %>
<%@ include file="../common/header.jsp" %>

<div class="page-container">
    <%@ include file="../common/topbar.jsp" %>
    <%@ include file="../common/sidebar.jsp" %>

    <main class="main-content">
        <h1>Gestión de Pedidos</h1>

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
                    <th>Núm. Pedido</th>
                    <th>Cliente</th>
                    <th>Total</th>
                    <th>Estado</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="pedido" items="${pedidos}">
                    <tr>
                        <td>${pedido.numeroPedido}</td>
                        <td>${pedido.nombreUsuario}</td>
                        <td><fmt:formatNumber value="${pedido.total}" type="currency" currencySymbol="$"/></td>
                        <td>${pedido.estado}</td>
                        <td><fmt:formatDate value="${pedido.fechaPedido}" pattern="dd/MM/yyyy"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/admin/pedidos" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="actualizarEstado">
                                <input type="hidden" name="id" value="${pedido.idPedido}">
                                <select name="estado" required>
                                    <option value="PENDIENTE" ${pedido.estado == 'PENDIENTE' ? 'selected' : ''}>Pendiente</option>
                                    <option value="ENVIADO" ${pedido.estado == 'ENVIADO' ? 'selected' : ''}>Enviado</option>
                                    <option value="ENTREGADO" ${pedido.estado == 'ENTREGADO' ? 'selected' : ''}>Entregado</option>
                                    <option value="CANCELADO" ${pedido.estado == 'CANCELADO' ? 'selected' : ''}>Cancelado</option>
                                </select>
                                <button type="submit">Actualizar</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty pedidos}">
                    <tr>
                        <td colspan="6" style="text-align:center;">No hay pedidos registrados</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </main>

    <%@ include file="../common/footer.jsp" %>
</div>
