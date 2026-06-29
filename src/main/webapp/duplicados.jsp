<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="seccion" value="duplicados"/>
<c:set var="titulo" value="Duplicados de titulos"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Duplicados | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <p class="subtitulo">Registra y consulta las solicitudes de duplicado de grados y titulos.</p>

    <c:if test="${not empty flash}"><div class="${flashOk ? 'aviso' : 'alerta'}">${flash}</div></c:if>
    <c:if test="${not empty error}"><div class="alerta">${error}</div></c:if>

    <div class="modulo-layout" style="margin-top:20px;">
        <section class="form-card">
            <h3 class="form-titulo">Nueva solicitud</h3>
            <p class="form-codigo">Codigo asignado: <strong>${codigoSugerido}</strong></p>
            <form action="${pageContext.request.contextPath}/duplicados" method="post">
                <div class="campo"><label for="n">Nombre del solicitante *</label>
                    <input type="text" id="n" name="solicitanteNombre" value="${param.solicitanteNombre}" required></div>
                <div class="campo"><label for="d">DNI *</label>
                    <input type="text" id="d" name="solicitanteDni" maxlength="8" pattern="\d{8}" title="8 digitos" value="${param.solicitanteDni}" required></div>
                <div class="campo"><label for="m">Motivo del duplicado *</label>
                    <select id="m" name="motivoDuplicado" required>
                        <option value="">Selecciona un motivo</option>
                        <option value="Perdida del titulo original">Perdida del titulo original</option>
                        <option value="Robo del titulo">Robo del titulo</option>
                        <option value="Deterioro del documento">Deterioro del documento</option>
                        <option value="Otro">Otro</option>
                    </select></div>
                <div class="campo"><label for="o">Observaciones</label>
                    <textarea id="o" name="observaciones" rows="3" placeholder="Opcional">${param.observaciones}</textarea></div>
                <button type="submit" class="btn">Registrar duplicado</button>
            </form>
        </section>

        <section>
            <div class="lista-cabecera">
                <span class="seccion-titulo" style="margin:0;">Solicitudes registradas</span>
                <span class="contador-pill">${duplicados.size()} en total</span>
            </div>
            <div class="card">
                <table>
                    <thead><tr><th>Codigo</th><th>Solicitante</th><th>DNI</th><th>Motivo</th><th>Estado</th><th>Fecha</th></tr></thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty duplicados}">
                                <tr><td colspan="6" class="vacio">Aun no hay duplicados registrados.</td></tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="d" items="${duplicados}">
                                    <tr>
                                        <td class="codigo">${d.codigo}</td>
                                        <td>${d.solicitanteNombre}</td>
                                        <td>${d.solicitanteDni}</td>
                                        <td>${d.motivoDuplicado}</td>
                                        <td><span class="estado e-${d.estado}">${d.estado}</span></td>
                                        <td><c:if test="${not empty d.fechaSolicitud}"><fmt:formatDate value="${d.fechaSolicitud}" pattern="dd/MM/yyyy"/></c:if></td>
                                    </tr>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </section>
    </div>

<%@ include file="/partes/layout_fin.jspf" %>
</body>
</html>
