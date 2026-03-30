<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error del servidor</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="page-container" style="display: flex; justify-content: center; align-items: center; min-height: 100vh;">
        <div style="text-align: center;">
            <h1 style="font-size: 72px; margin: 0;">500</h1>
            <h2>Error del servidor</h2>
            <p>Ocurrió un error al procesar su solicitud.</p>
            <p><a href="${pageContext.request.contextPath}/admin/dashboard" style="color: #4CAF50;">Volver al Panel de Administración</a></p>
        </div>
    </div>
</body>
</html>
