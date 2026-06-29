package com.sistema.tramites.controller;

import com.sistema.tramites.model.Tramite;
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
 * CONTROLADOR (MVC) del modulo de Expedientes (listado).
 * GET  /expedientes[?estado=X] -> lista todos / filtra por estado.
 * POST /expedientes            -> cambia el estado de un expediente.
 * Usa la CAPA DE SERVICIO.
 */
@WebServlet(name = "ExpedienteController", urlPatterns = {"/expedientes"})
public class ExpedienteController extends HttpServlet {

    private final TramiteServicio servicio = new TramiteServicioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (sinSesion(request, response)) return;

        HttpSession sesion = request.getSession();
        request.setAttribute("usuario", sesion.getAttribute("usuario"));

        String filtro = request.getParameter("estado");
        List<Tramite> expedientes = servicio.listarPorEstado(filtro);

        request.setAttribute("expedientes", expedientes);
        request.setAttribute("filtro", filtro == null ? "" : filtro);
        request.setAttribute("estados", TramiteServicio.ESTADOS);

        Object flash = sesion.getAttribute("flash");
        if (flash != null) {
            request.setAttribute("flash", flash);
            request.setAttribute("flashOk", sesion.getAttribute("flashOk"));
            sesion.removeAttribute("flash");
            sesion.removeAttribute("flashOk");
        }
        request.getRequestDispatcher("expedientes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (sinSesion(request, response)) return;

        boolean ok = false;
        String mensaje;
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            ok = servicio.cambiarEstado(id, request.getParameter("nuevoEstado"));
            mensaje = ok ? "Estado actualizado correctamente." : "No se pudo actualizar el estado.";
        } catch (NumberFormatException e) {
            mensaje = "Solicitud invalida.";
        } catch (IllegalArgumentException e) {
            mensaje = e.getMessage();
        }

        HttpSession sesion = request.getSession();
        sesion.setAttribute("flash", mensaje);
        sesion.setAttribute("flashOk", ok);
        response.sendRedirect(request.getContextPath() + "/expedientes");
    }

    private boolean sinSesion(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return true;
        }
        return false;
    }
}
