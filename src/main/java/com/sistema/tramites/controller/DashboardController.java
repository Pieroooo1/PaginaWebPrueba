package com.sistema.tramites.controller;

import com.sistema.tramites.model.Tramite;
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
import java.util.List;
import java.util.Map;

/**
 * CONTROLADOR (MVC) del panel principal.
 * Pide las estadisticas y los recientes a la CAPA DE SERVICIO.
 */
@WebServlet(name = "DashboardController", urlPatterns = {"/dashboard"})
public class DashboardController extends HttpServlet {

    private final TramiteServicio servicio = new TramiteServicioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        Map<String, Integer> estadisticas = servicio.obtenerEstadisticas();
        List<Tramite> recientes = servicio.listarRecientes(5);

        request.setAttribute("usuario", usuario);
        request.setAttribute("stats", estadisticas);
        request.setAttribute("recientes", recientes);

        request.getRequestDispatcher("principal.jsp").forward(request, response);
    }
}
