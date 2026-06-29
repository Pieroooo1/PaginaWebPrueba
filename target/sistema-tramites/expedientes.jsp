<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="seccion" value="expedientes"/>
<c:set var="titulo" value="Expedientes"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Expedientes | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <p class="subtitulo">Seguimiento digital de todos los tramites y sus documentos.</p>

    <c:if test="${not empty flash}"><div class="${flashOk ? 'aviso' : 'alerta'}" style="margin-top:16px;">${flash}</div></c:if>

    <div class="filtros" style="margin-top:18px;">
        <a class="filtro-chip ${empty filtro ? 'activo' : ''}" href="${pageContext.request.contextPath}/expedientes">Todos</a>
        <c:forEach var="e" items="${estados}">
            <a class="filtro-chip ${filtro == e ? 'activo' : ''}" href="${pageContext.request.contextPath}/expedientes?estado=${e}">${e}</a>
        </c:forEach>
    </div>

    <div class="lista-cabecera">
        <span class="seccion-titulo" style="margin:0;">Listado de expedientes</span>
        <span class="contador-pill">${expedientes.size()} expediente(s)</span>
    </div>

    <div class="card">
        <table>
            <thead><tr><th>Codigo</th><th>Tipo</th><th>Solicitante</th><th>Estado</th><th>Fecha</th><th>Cambiar estado</th><th></th></tr></thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty expedientes}">
                        <tr><td colspan="7" class="vacio">No hay expedientes que coincidan con el filtro.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="ex" items="${expedientes}">
                            <tr>
                                <td class="codigo">${ex.codigo}</td>
                                <td><span class="chip ${ex.tipo == 'DUPLICADO' ? 'chip-dup' : 'chip-tra'}">${ex.tipo == 'DUPLICADO' ? 'Duplicado' : 'Traslado'}</span></td>
                                <td>${ex.solicitanteNombre}<br><small style="color:var(--apagado);">${ex.solicitanteDni}</small></td>
                                <td><span class="estado e-${ex.estado}">${ex.estado}</span></td>
                                <td><c:if test="${not empty ex.fechaSolicitud}"><fmt:formatDate value="${ex.fechaSolicitud}" pattern="dd/MM/yyyy"/></c:if></td>
                                <td>
                                    <form action="${pageContext.request.contextPath}/expedientes" method="post" class="form-estado">
                                        <input type="hidden" name="id" value="${ex.id}">
                                        <select name="nuevoEstado">
                                            <c:forEach var="e" items="${estados}">
                                                <option value="${e}" ${ex.estado == e ? 'selected' : ''}>${e}</option>
                                            </c:forEach>
                                        </select>
                                        <button type="submit" class="btn-mini">Guardar</button>
                                    </form>
                                </td>
                                <td><a class="link-ver" href="${pageContext.request.contextPath}/expediente?id=${ex.id}">Ver</a></td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>

<%@ include file="/partes/layout_fin.jspf" %>
</body>
</html>
