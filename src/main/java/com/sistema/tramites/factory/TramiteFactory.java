package com.sistema.tramites.factory;

import com.sistema.tramites.model.Duplicado;
import com.sistema.tramites.model.Tramite;
import com.sistema.tramites.model.Traslado;

/**
 * Fabrica de tramites.
 *
 * PATRON: Factory Method.
 * Centraliza la creacion de objetos Tramite. El resto del sistema no usa
 * "new Duplicado()" ni "new Traslado()" directamente: le pide a la fabrica
 * el tipo que necesita. Si manana se agrega un nuevo tipo (ej. Convalidacion),
 * solo se modifica esta clase, no todo el sistema (escalabilidad).
 */
public class TramiteFactory {

    /**
     * Crea el objeto Tramite correspondiente al tipo solicitado.
     *
     * @param tipo "DUPLICADO" o "TRASLADO" (no distingue mayusculas/minusculas)
     * @return una instancia concreta de Tramite
     * @throws IllegalArgumentException si el tipo no es reconocido
     */
    public static Tramite crearTramite(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de tramite no puede ser nulo.");
        }

        switch (tipo.trim().toUpperCase()) {
            case "DUPLICADO":
                return new Duplicado();
            case "TRASLADO":
                return new Traslado();
            default:
                throw new IllegalArgumentException("Tipo de tramite desconocido: " + tipo);
        }
    }
}
