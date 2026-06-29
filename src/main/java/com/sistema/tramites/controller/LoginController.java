package com.sistema.tramites.controller;

import com.sistema.tramites.model.Usuario;
import com.sistema.tramites.strategy.AuthAdministrador;
import com.sistema.tramites.strategy.EstrategiaAuth;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * CONTROLADOR (MVC) del inicio de sesion.
 *
 * Recibe el formulario de index.jsp, delega la validacion al paquete strategy
 * y, si es correcta, abre la sesion y redirige al DashboardController.
 */
@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {

    // El controlador depende de la INTERFAZ, no de la clase concreta (Strategy).
    private final EstrategiaAuth estrategia = new AuthAdministrador();

    /** GET /login -> muestra el formulario de login. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    /** POST /login -> valida credenciales. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String clave   = request.getParameter("clave");

        Usuario autenticado = estrategia.autenticar(usuario, clave);

        if (autenticado != null) {
            // Login correcto: se guarda el usuario en la sesion.
            HttpSession sesion = request.getSession(true);
            sesion.setAttribute("usuario", autenticado);
            // Se redirige al dashboard para que cargue las estadisticas reales.
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            // Login fallido: se vuelve al formulario con un mensaje.
            request.setAttribute("error", "Usuario o contrasena incorrectos.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}
