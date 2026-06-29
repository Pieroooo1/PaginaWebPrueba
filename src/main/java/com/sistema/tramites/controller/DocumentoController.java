package com.sistema.tramites.controller;

import com.sistema.tramites.model.Documento;
import com.sistema.tramites.service.DocumentoServicio;
import com.sistema.tramites.service.DocumentoServicioImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * CONTROLADOR (MVC) de documentos adjuntos.
 *
 * POST /documento (multipart) -> sube un PDF a un expediente.
 * GET  /documento?id=N        -> descarga / muestra el PDF.
 *
 * @MultipartConfig habilita la recepcion de archivos en este servlet.
 */
@WebServlet(name = "DocumentoController", urlPatterns = {"/documento"})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,        // 1 MB en memoria, luego a disco temporal
        maxFileSize       = 10L * 1024 * 1024,  // 10 MB por archivo
        maxRequestSize    = 12L * 1024 * 1024   // 12 MB por peticion
)
public class DocumentoController extends HttpServlet {

    private final DocumentoServicio servicio = new DocumentoServicioImpl();

    /** Descarga del PDF. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        Documento doc = servicio.descargar(id);
        if (doc == null || doc.getContenido() == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType(doc.getTipoMime());
        response.setContentLength(doc.getContenido().length);
        // "inline" abre el PDF en el navegador; usa "attachment" para forzar descarga.
        response.setHeader("Content-Disposition",
                "inline; filename=\"" + doc.getNombreArchivo() + "\"");

        try (OutputStream out = response.getOutputStream()) {
            out.write(doc.getContenido());
        }
    }

    /** Subida del PDF. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int tramiteId;
        try {
            tramiteId = Integer.parseInt(request.getParameter("tramiteId"));
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/expedientes");
            return;
        }

        String mensaje;
        boolean ok = false;
        try {
            Part parte = request.getPart("archivo");
            if (parte == null || parte.getSize() == 0) {
                throw new IllegalArgumentException("Selecciona un archivo PDF.");
            }

            byte[] contenido;
            try (InputStream in = parte.getInputStream()) {
                contenido = in.readAllBytes();
            }

            ok = servicio.adjuntar(tramiteId,
                    parte.getSubmittedFileName(),
                    parte.getContentType(),
                    contenido);

            mensaje = ok ? "Documento adjuntado correctamente."
                         : "No se pudo guardar el documento.";

        } catch (IllegalArgumentException e) {
            mensaje = e.getMessage();
        }

        sesion.setAttribute("flash", mensaje);
        sesion.setAttribute("flashOk", ok);
        response.sendRedirect(request.getContextPath() + "/expediente?id=" + tramiteId);
    }
}
