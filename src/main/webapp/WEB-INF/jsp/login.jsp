<%@ include file="common/header.jsp" %>

<div class="page-container" style="display: grid; grid-template-columns: 1fr; grid-template-rows: auto 1fr auto; min-height: 100vh;">
    <div class="main-content" style="display: flex; justify-content: center; align-items: center;">
        <div style="width: 400px; padding: 40px; border: 1px solid #ccc; border-radius: 8px; background-color: #f9f9f9;">
            <h1 style="text-align: center; margin-bottom: 30px;">Panel de Administración</h1>

            <c:if test="${not empty error}">
                <div style="background-color: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border: 1px solid #f5c6cb; border-radius: 4px;">
                    ${error}
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/admin/login" method="post">
                <div class="form-group">
                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" value="${email}" required>
                </div>

                <div class="form-group">
                    <label for="password">Contraseña:</label>
                    <input type="password" id="password" name="password" required>
                </div>

                <button type="submit" style="width: 100%; padding: 12px; background-color: #4CAF50; color: white; border: none; cursor: pointer; font-size: 16px;">
                    Iniciar Sesión
                </button>
            </form>

            <div style="margin-top: 20px; text-align: center; color: #666; font-size: 14px;">
                <p>Usuario de prueba:</p>
                <p><strong>Email:</strong> admin@ecommerce.com</p>
                <p><strong>Contraseña:</strong> admin123</p>
            </div>
        </div>
    </div>

    <%@ include file="common/footer.jsp" %>
</div>
