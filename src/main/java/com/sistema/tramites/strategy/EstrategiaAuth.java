package com.sistema.tramites.strategy;

import com.sistema.tramites.model.Usuario;

/**
 * Contrato de autenticacion.
 *
 * PATRON: Strategy.
 * Define la regla general para iniciar sesion. Manana podriamos tener
 * AuthAdministrador, AuthDocente, AuthLDAP, etc., cada una con su propia logica,
 * y el LoginController no necesitaria cambiar: solo cambia la estrategia que recibe.
 */
public interface EstrategiaAuth {

    /**
     * Valida credenciales.
     *
     * @param usuario nombre de usuario
     * @param clave   contrasena
     * @return el Usuario autenticado, o null si las credenciales son invalidas.
     */
    Usuario autenticar(String usuario, String clave);
}
