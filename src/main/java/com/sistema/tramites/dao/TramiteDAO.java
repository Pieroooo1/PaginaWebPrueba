package com.sistema.tramites.dao;

import com.sistema.tramites.model.Tramite;

import java.util.List;
import java.util.Map;

/**
 * Data Access Object para tramites.
 *
 * PATRON: DAO.
 * Define el "contrato" de acceso a datos. La capa de negocio y los controladores
 * dependen de esta interfaz, no de los detalles de SQL Server. Asi se podria
 * cambiar el motor de base de datos sin tocar los controladores.
 */
public interface TramiteDAO {

    /** Cantidad de tramites en un estado dado (PENDIENTE, APROBADO, etc.). */
    int contarPorEstado(String estado);

    /** Cantidad de tramites de un tipo dado (DUPLICADO, TRASLADO). */
    int contarPorTipo(String tipo);

    /** Total de tramites registrados. */
    int contarTotal();

    /**
     * Devuelve un mapa con todos los contadores que necesita el dashboard:
     * total, duplicados, traslados, pendientes, aprobados, finalizados, etc.
     */
    Map<String, Integer> obtenerEstadisticas();

    /** Lista los ultimos tramites registrados, ordenados por fecha. */
    List<Tramite> listarRecientes(int limite);

    /** Lista todos los tramites de un tipo (DUPLICADO o TRASLADO), ordenados por fecha. */
    List<Tramite> listarPorTipo(String tipo);

    /** Lista todos los tramites del sistema, ordenados por fecha. */
    List<Tramite> listarTodos();

    /** Busca un tramite por su ID (null si no existe). */
    Tramite buscarPorId(int id);

    /** Cambia el estado de un tramite (PENDIENTE, EN_PROCESO, APROBADO...). */
    boolean actualizarEstado(int id, String nuevoEstado);

    /** Genera el siguiente codigo correlativo para un tipo (ej. DUP-2026-0005). */
    String generarCodigo(String tipo);

    /** Inserta un nuevo tramite (creado previamente con TramiteFactory). */
    boolean registrar(Tramite tramite);
}
