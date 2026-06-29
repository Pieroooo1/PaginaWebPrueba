package com.sistema.tramites.controller;

import com.sistema.tramites.model.Usuario;
import com.sistema.tramites.service.TramiteServicio;
import com.sistema.tramites.service.TramiteServicioImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

/**
 * CONTROLADOR (MVC) del modulo de Reportes.
 * Consolida estadisticas desde la CAPA DE SERVICIO.
 */
@WebServlet(name = "ReporteController", urlPatterns = {"/reportes"})
public class ReporteController extends HttpServlet {

    private final TramiteServicio servicio = new TramiteServicioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Map<String, Integer> stats = servicio.obtenerEstadisticas();

        int maxEstado = 1;
        for (String clave : new String[]{"pendientes", "enProceso", "aprobados", "rechazados", "finalizados"}) {
            maxEstado = Math.max(maxEstado, stats.getOrDefault(clave, 0));
        }

        request.setAttribute("usuario", (Usuario) sesion.getAttribute("usuario"));
        request.setAttribute("stats", stats);
        request.setAttribute("maxEstado", maxEstado);

        request.getRequestDispatcher("reportes.jsp").forward(request, response);
    }
}
