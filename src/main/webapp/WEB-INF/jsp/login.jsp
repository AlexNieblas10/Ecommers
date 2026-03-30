<%@ page pageEncoding="UTF-8" %>
<%@ include file="common/header.jsp" %>

<div style="display: flex; justify-content: center; align-items: center; min-height: 80vh;">
    <div class="info-box" style="width: 450px; padding: 40px; border: 2px solid #000;">
        <h1 class="text-center" style="border-bottom: none; margin-bottom: 30px;">Panel de Administración</h1>

        <c:if test="${not empty error}">
            <div style="background-color: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border: 1px solid #f5c6cb;">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/admin/login" method="post" style="max-width: 100%;">
            <div class="form-group">
                <label for="email" style="width: 100px;">Email:</label>
                <input type="email" id="email" name="email" value="${email}" required style="width: 250px;">
            </div>

            <div class="form-group">
                <label for="password" style="width: 100px;">Contraseña:</label>
                <input type="password" id="password" name="password" required style="width: 250px;">
            </div>

            <div class="text-center mt-20">
                <button type="submit" style="width: 200px; padding: 10px; font-weight: bold;">
                    Iniciar Sesión
                </button>
            </div>
        </form>

        <div style="margin-top: 30px; text-align: center; color: #333; font-size: 14px; border-top: 1px dashed #000; padding-top: 20px;">
            <p><strong>Usuario de prueba:</strong></p>
            <p>Email: admin@ecommerce.com</p>
            <p>Contraseña: admin123</p>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
