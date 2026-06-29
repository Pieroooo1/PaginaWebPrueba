<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="seccion" value="traslados"/>
<c:set var="titulo" value="Traslados de grados"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Traslados | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <p class="subtitulo">Registra y consulta los traslados de grados y titulos a otras instituciones.</p>

    <c:if test="${not empty flash}"><div class="${flashOk ? 'aviso' : 'alerta'}">${flash}</div></c:if>
    <c:if test="${not empty error}"><div class="alerta">${error}</div></c:if>

    <div class="modulo-layout" style="margin-top:20px;">
        <section class="form-card">
            <h3 class="form-titulo">Nueva solicitud</h3>
            <p class="form-codigo">Codigo asignado: <strong>${codigoSugerido}</strong></p>
            <form action="${pageContext.request.contextPath}/traslados" method="post">
                <div class="campo"><label for="n">Nombre del solicitante *</label>
                    <input type="text" id="n" name="solicitanteNombre" value="${param.solicitanteNombre}" required></div>
                <div class="campo"><label for="d">DNI *</label>
                    <input type="text" id="d" name="solicitanteDni" maxlength="8" pattern="\d{8}" title="8 digitos" value="${param.solicitanteDni}" required></div>
                <div class="campo"><label for="i">Institucion de destino *</label>
                    <input type="text" id="i" name="institucionDestino" placeholder="Ej. IESPP Tarapoto" value="${param.institucionDestino}" required></div>
                <div class="campo"><label for="o">Observaciones</label>
                    <textarea id="o" name="observaciones" rows="3" placeholder="Opcional">${param.observaciones}</textarea></div>
                <button type="submit" class="btn">Registrar traslado</button>
            </form>
        </section>

        <section>
            <div class="lista-cabecera">
                <span class="seccion-titulo" style="margin:0;">Solicitudes registradas</span>
                <span class="contador-pill">${traslados.size()} en total</span>
            </div>
            <div class="card">
                <table>
                    <thead><tr><th>Codigo</th><th>Solicitante</th><th>DNI</th><th>Destino</th><th>Estado</th><th>Fecha</th></tr></thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty traslados}">
                                <tr><td colspan="6" class="vacio">Aun no hay traslados registrados.</td></tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="t" items="${traslados}">
                                    <tr>
                                        <td class="codigo">${t.codigo}</td>
                                        <td>${t.solicitanteNombre}</td>
                                        <td>${t.solicitanteDni}</td>
                                        <td>${t.institucionDestino}</td>
                                        <td><span class="estado e-${t.estado}">${t.estado}</span></td>
                                        <td><c:if test="${not empty t.fechaSolicitud}"><fmt:formatDate value="${t.fechaSolicitud}" pattern="dd/MM/yyyy"/></c:if></td>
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
