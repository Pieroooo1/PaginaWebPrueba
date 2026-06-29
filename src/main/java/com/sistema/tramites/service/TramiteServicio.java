package com.sistema.tramites.service;

import com.sistema.tramites.model.Tramite;

import java.util.List;
import java.util.Map;

/**
 * CAPA DE SERVICIO de tramites.
 *
 * Aqui vive la LOGICA DE NEGOCIO (validaciones, reglas, orquestacion).
 * Los controladores hablan con esta capa, no directamente con el DAO.
 * Esto separa responsabilidades: el controlador maneja la web, el servicio
 * las reglas, y el DAO solo el acceso a datos.
 */
public interface TramiteServicio {

    /** Estados validos del flujo de un tramite. */
    String[] ESTADOS = {"PENDIENTE", "EN_PROCESO", "APROBADO", "RECHAZADO", "FINALIZADO"};

    /**
     * Registra un duplicado. Valida los datos antes de guardar.
     * @return el tramite creado (con su codigo), o null si fallo el guardado.
     * @throws IllegalArgumentException si los datos no son validos.
     */
    Tramite registrarDuplicado(String nombre, String dni, String motivo, String observaciones);

    /**
     * Registra un traslado. Valida los datos antes de guardar.
     * @return el tramite creado, o null si fallo el guardado.
     * @throws IllegalArgumentException si los datos no son validos.
     */
    Tramite registrarTraslado(String nombre, String dni, String institucion, String observaciones);

    List<Tramite> listarPorTipo(String tipo);

    List<Tramite> listarTodos();

    List<Tramite> listarPorEstado(String estado);

    Tramite buscarPorId(int id);

    /** Cambia el estado validando que sea uno permitido. */
    boolean cambiarEstado(int id, String nuevoEstado);

    Map<String, Integer> obtenerEstadisticas();

    List<Tramite> listarRecientes(int limite);

    /** Codigo sugerido para el proximo tramite de ese tipo (para mostrar en el formulario). */
    String codigoSugerido(String tipo);
}
