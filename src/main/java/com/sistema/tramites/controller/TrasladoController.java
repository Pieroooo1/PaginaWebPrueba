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
 * CONTROLADOR (MVC) del modulo de Traslados.
 * Delega la logica a la CAPA DE SERVICIO (TramiteServicio).
 */
@WebServlet(name = "TrasladoController", urlPatterns = {"/traslados"})
public class TrasladoController extends HttpServlet {

    private final TramiteServicio servicio = new TramiteServicioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (sinSesion(request, response)) return;
        cargarVista(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (sinSesion(request, response)) return;

        try {
            Tramite creado = servicio.registrarTraslado(
                    request.getParameter("solicitanteNombre"),
                    request.getParameter("solicitanteDni"),
                    request.getParameter("institucionDestino"),
                    request.getParameter("observaciones"));

            HttpSession sesion = request.getSession();
            if (creado != null) {
                sesion.setAttribute("flash", "Traslado " + creado.getCodigo() + " registrado correctamente.");
                sesion.setAttribute("flashOk", true);
            } else {
                sesion.setAttribute("flash", "No se pudo registrar el traslado. Revisa la conexion a la base de datos.");
                sesion.setAttribute("flashOk", false);
            }
            response.sendRedirect(request.getContextPath() + "/traslados");

        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            cargarVista(request, response);
        }
    }

    private void cargarVista(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession();
        request.setAttribute("usuario", sesion.getAttribute("usuario"));

        List<Tramite> traslados = servicio.listarPorTipo("TRASLADO");
        request.setAttribute("traslados", traslados);
        request.setAttribute("codigoSugerido", servicio.codigoSugerido("TRASLADO"));

        Object flash = sesion.getAttribute("flash");
        if (flash != null) {
            request.setAttribute("flash", flash);
            request.setAttribute("flashOk", sesion.getAttribute("flashOk"));
            sesion.removeAttribute("flash");
            sesion.removeAttribute("flashOk");
        }
        request.getRequestDispatcher("traslados.jsp").forward(request, response);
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
