package com.sistema.tramites.controller;

import com.sistema.tramites.model.Documento;
import com.sistema.tramites.model.Tramite;
import com.sistema.tramites.service.DocumentoServicio;
import com.sistema.tramites.service.DocumentoServicioImpl;
import com.sistema.tramites.service.TramiteServicio;
import com.sistema.tramites.service.TramiteServicioImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * CONTROLADOR (MVC) del DETALLE de un expediente.
 * GET /expediente?id=N -> muestra los datos del tramite y sus documentos adjuntos.
 */
@WebServlet(name = "ExpedienteDetalleController", urlPatterns = {"/expediente"})
public class ExpedienteDetalleController extends HttpServlet {

    private final TramiteServicio tramiteServicio = new TramiteServicioImpl();
    private final DocumentoServicio documentoServicio = new DocumentoServicioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/expedientes");
            return;
        }

        Tramite tramite = tramiteServicio.buscarPorId(id);
        if (tramite == null) {
            response.sendRedirect(request.getContextPath() + "/expedientes");
            return;
        }

        List<Documento> documentos = documentoServicio.listarPorTramite(id);

        request.setAttribute("usuario", sesion.getAttribute("usuario"));
        request.setAttribute("tramite", tramite);
        request.setAttribute("documentos", documentos);
        request.setAttribute("estados", TramiteServicio.ESTADOS);

        Object flash = sesion.getAttribute("flash");
        if (flash != null) {
            request.setAttribute("flash", flash);
            request.setAttribute("flashOk", sesion.getAttribute("flashOk"));
            sesion.removeAttribute("flash");
            sesion.removeAttribute("flashOk");
        }

        request.getRequestDispatcher("expediente.jsp").forward(request, response);
    }
}
