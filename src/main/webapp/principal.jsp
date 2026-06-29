<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="seccion" value="dashboard"/>
<c:set var="titulo" value="Panel de control"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <p class="subtitulo">Resumen del estado actual de los tramites academicos.</p>

    <p class="seccion-titulo">Resumen de tramites</p>
    <section class="grid-stats">
        <div class="stat c-azul"><div class="num">${stats.total}</div><div class="lbl">Total de tramites</div></div>
        <div class="stat c-sello"><div class="num">${stats.duplicados}</div><div class="lbl">Duplicados</div></div>
        <div class="stat c-ambar"><div class="num">${stats.pendientes}</div><div class="lbl">Pendientes</div></div>
        <div class="stat c-verde"><div class="num">${stats.aprobados + stats.finalizados}</div><div class="lbl">Aprobados / Finalizados</div></div>
    </section>

    <p class="seccion-titulo">Modulos</p>
    <section class="grid-modulos">
        <a class="modulo" href="${pageContext.request.contextPath}/duplicados">
            <div class="ico"><svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8"><rect x="8" y="8" width="12" height="13" rx="2"/><path d="M4 16V4a2 2 0 0 1 2-2h8"/></svg></div>
            <h3>Duplicados</h3><p><strong>${stats.duplicados}</strong> solicitudes registradas.</p>
        </a>
        <a class="modulo" href="${pageContext.request.contextPath}/traslados">
            <div class="ico"><svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M5 12h14M13 6l6 6-6 6"/></svg></div>
            <h3>Traslados</h3><p><strong>${stats.traslados}</strong> solicitudes registradas.</p>
        </a>
        <a class="modulo" href="${pageContext.request.contextPath}/expedientes">
            <div class="ico"><svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M3 7a2 2 0 0 1 2-2h4l2 2h8a2 2 0 0 1 2 2v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/></svg></div>
            <h3>Expedientes</h3><p>Seguimiento y documentos.</p>
        </a>
        <a class="modulo" href="${pageContext.request.contextPath}/reportes">
            <div class="ico"><svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M4 20V10M10 20V4M16 20v-7M22 20H2"/></svg></div>
            <h3>Reportes</h3><p>Estadisticas consolidadas.</p>
        </a>
    </section>

    <p class="seccion-titulo">Tramites recientes</p>
    <section class="card">
        <table>
            <thead><tr><th>Codigo</th><th>Tipo</th><th>Solicitante</th><th>DNI</th><th>Estado</th><th>Fecha</th></tr></thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty recientes}">
                        <tr><td colspan="6" class="vacio">No hay tramites para mostrar.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="t" items="${recientes}">
                            <tr>
                                <td class="codigo">${t.codigo}</td>
                                <td><span class="chip ${t.tipo == 'DUPLICADO' ? 'chip-dup' : 'chip-tra'}">${t.tipo == 'DUPLICADO' ? 'Duplicado' : 'Traslado'}</span></td>
                                <td>${t.solicitanteNombre}</td>
                                <td>${t.solicitanteDni}</td>
                                <td><span class="estado e-${t.estado}">${t.estado}</span></td>
                                <td><c:if test="${not empty t.fechaSolicitud}"><fmt:formatDate value="${t.fechaSolicitud}" pattern="dd/MM/yyyy"/></c:if></td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </section>

<%@ include file="/partes/layout_fin.jspf" %>
</body>
</html>
