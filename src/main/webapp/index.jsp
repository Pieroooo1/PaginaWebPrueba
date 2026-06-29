<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Acceso | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<div class="login-wrap">
    <aside class="login-marca">
        <div class="institucion">
            <svg class="sello" viewBox="0 0 100 100" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
                <circle cx="50" cy="50" r="46" stroke="#E0BB6A" stroke-width="2"/>
                <circle cx="50" cy="50" r="38" stroke="#E0BB6A" stroke-width="1" stroke-dasharray="2 3"/>
                <path d="M50 24l5.5 11.8 12.9 1.8-9.4 9 2.3 12.8L50 64.3 38.7 70.2l2.3-12.8-9.4-9 12.9-1.8z" fill="#E0BB6A"/>
            </svg>
            <p class="eyebrow" style="margin-top:18px;">EESPP Lamas</p>
            <h1 class="serif">Gestion y automatizacion de tramites academicos</h1>
            <p>Duplicados y traslados de grados y titulos, sin expedientes fisicos ni procesos manuales.</p>
        </div>
        <p class="pie">Escuela de Educacion Superior Pedagogica Publica de Lamas &middot; Plataforma administrativa</p>
    </aside>

    <main class="login-form-area">
        <div class="login-card">
            <h2 class="titulo">Iniciar sesion</h2>
            <p class="subtitulo">Ingresa tus credenciales de administrador.</p>

            <c:if test="${not empty error}"><div class="alerta">${error}</div></c:if>

            <form action="${pageContext.request.contextPath}/login" method="post">
                <div class="campo">
                    <label for="usuario">Usuario</label>
                    <input type="text" id="usuario" name="usuario" autocomplete="username" placeholder="admin" required autofocus>
                </div>
                <div class="campo">
                    <label for="clave">Contrasena</label>
                    <input type="password" id="clave" name="clave" autocomplete="current-password" placeholder="Tu contrasena" required>
                </div>
                <button type="submit" class="btn">Ingresar al sistema</button>
            </form>

            <p class="hint">Acceso restringido al personal administrativo autorizado.</p>
        </div>
    </main>
</div>
</body>
</html>
