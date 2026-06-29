<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="seccion" value="expedientes"/>
<c:set var="titulo" value="Detalle del expediente"/>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${tramite.codigo} | Sistema de Tramites EESPP Lamas</title>
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>
<%@ include file="/partes/layout_inicio.jspf" %>

    <a class="volver" href="${pageContext.request.contextPath}/expedientes">
        <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M11 6l-6 6 6 6"/></svg>
        Volver a expedientes
    </a>

    <c:if test="${not empty flash}"><div class="${flashOk ? 'aviso' : 'alerta'}">${flash}</div></c:if>

    <div class="detalle-grid">
        <!-- Ficha del tramite -->
        <section class="ficha">
            <div class="ficha-cab">
                <div>
                    <span class="codigo serif">${tramite.codigo}</span>
                    <div style="margin-top:6px;">
                        <span class="chip ${tramite.tipo == 'DUPLICADO' ? 'chip-dup' : 'chip-tra'}">${tramite.tipo == 'DUPLICADO' ? 'Duplicado' : 'Traslado'}</span>
                    </div>
                </div>
                <span class="estado e-${tramite.estado}">${tramite.estado}</span>
            </div>
            <div class="datos">
                <div class="dato"><label>Solicitante</label><span>${tramite.solicitanteNombre}</span></div>
                <div class="dato"><label>DNI</label><span>${tramite.solicitanteDni}</span></div>
                <c:if test="${tramite.tipo == 'DUPLICADO'}">
                    <div class="dato full"><label>Motivo del duplicado</label><span>${tramite.motivoDuplicado}</span></div>
                </c:if>
                <c:if test="${tramite.tipo == 'TRASLADO'}">
                    <div class="dato full"><label>Institucion de destino</label><span>${tramite.institucionDestino}</span></div>
                </c:if>
                <div class="dato"><label>Fecha de solicitud</label>
                    <span><c:if test="${not empty tramite.fechaSolicitud}"><fmt:formatDate value="${tramite.fechaSolicitud}" pattern="dd/MM/yyyy HH:mm"/></c:if></span></div>
                <div class="dato"><label>Documentos adjuntos</label><span>${documentos.size()}</span></div>
                <c:if test="${not empty tramite.observaciones}">
                    <div class="dato full"><label>Observaciones</label><span>${tramite.observaciones}</span></div>
                </c:if>
            </div>
        </section>

        <!-- Documentos -->
        <section class="doc-card">
            <h3>Documentos (PDF)</h3>
            <p class="nota">Adjunta los requisitos: DNI, denuncia, comprobante de pago, etc.</p>

            <div class="doc-lista">
                <c:choose>
                    <c:when test="${empty documentos}">
                        <div class="doc-vacio">Aun no hay documentos adjuntos.</div>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="doc" items="${documentos}">
                            <a class="doc-item" href="${pageContext.request.contextPath}/documento?id=${doc.id}" target="_blank">
                                <span class="doc-ico"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><path d="M14 2v6h6"/></svg></span>
                                <span class="doc-meta">
                                    <b>${doc.nombreArchivo}</b>
                                    <span>${doc.tamanoLegible} &middot; <fmt:formatDate value="${doc.fechaSubida}" pattern="dd/MM/yyyy"/></span>
                                </span>
                            </a>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>

            <form action="${pageContext.request.contextPath}/documento" method="post" enctype="multipart/form-data">
                <input type="hidden" name="tramiteId" value="${tramite.id}">
                <div class="dropzone">
                    <input type="file" name="archivo" accept="application/pdf" required>
                </div>
                <button type="submit" class="btn">Adjuntar PDF</button>
            </form>
        </section>
    </div>

<%@ include file="/partes/layout_fin.jspf" %>
</body>
</html>
