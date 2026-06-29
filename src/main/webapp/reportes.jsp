<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="seccion" value="reportes"/>
<c:set var="titulo" value="Reportes"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reportes | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <p class="subtitulo">Estadisticas consolidadas de todos los tramites del sistema.</p>

    <p class="seccion-titulo">Resumen general</p>
    <section class="grid-stats" style="grid-template-columns:repeat(3,1fr);">
        <div class="stat c-azul"><div class="num">${stats.total}</div><div class="lbl">Tramites en total</div></div>
        <div class="stat c-sello"><div class="num">${stats.duplicados}</div><div class="lbl">Duplicados</div></div>
        <div class="stat c-azul"><div class="num">${stats.traslados}</div><div class="lbl">Traslados</div></div>
    </section>

    <p class="seccion-titulo">Tramites por estado</p>
    <section class="card" style="padding:26px;">
        <c:choose>
            <c:when test="${stats.total == 0}">
                <p class="vacio">Aun no hay datos para generar reportes.</p>
            </c:when>
            <c:otherwise>
                <div class="chart">
                    <div class="chart-fila"><span class="chart-lbl">Pendientes</span><div class="chart-track"><div class="chart-bar bar-ambar" style="width:${stats.pendientes * 100 / maxEstado}%;"></div></div><span class="chart-val">${stats.pendientes}</span></div>
                    <div class="chart-fila"><span class="chart-lbl">En proceso</span><div class="chart-track"><div class="chart-bar bar-azul" style="width:${stats.enProceso * 100 / maxEstado}%;"></div></div><span class="chart-val">${stats.enProceso}</span></div>
                    <div class="chart-fila"><span class="chart-lbl">Aprobados</span><div class="chart-track"><div class="chart-bar bar-verde" style="width:${stats.aprobados * 100 / maxEstado}%;"></div></div><span class="chart-val">${stats.aprobados}</span></div>
                    <div class="chart-fila"><span class="chart-lbl">Rechazados</span><div class="chart-track"><div class="chart-bar bar-rojo" style="width:${stats.rechazados * 100 / maxEstado}%;"></div></div><span class="chart-val">${stats.rechazados}</span></div>
                    <div class="chart-fila"><span class="chart-lbl">Finalizados</span><div class="chart-track"><div class="chart-bar bar-verde" style="width:${stats.finalizados * 100 / maxEstado}%;"></div></div><span class="chart-val">${stats.finalizados}</span></div>
                </div>

                <p class="seccion-titulo" style="margin-top:30px;">Distribucion por tipo</p>
                <div class="prop-bar">
                    <c:if test="${stats.duplicados > 0}"><div class="prop-seg seg-sello" style="width:${stats.duplicados * 100 / stats.total}%;">Duplicados ${stats.duplicados}</div></c:if>
                    <c:if test="${stats.traslados > 0}"><div class="prop-seg seg-azul" style="width:${stats.traslados * 100 / stats.total}%;">Traslados ${stats.traslados}</div></c:if>
                </div>
            </c:otherwise>
        </c:choose>
    </section>

    <p style="margin-top:20px;color:var(--apagado);font-size:13px;">Reporte generado desde la base de datos en tiempo real.</p>

<%@ include file="/partes/layout_fin.jspf" %>
</body>
</html>
