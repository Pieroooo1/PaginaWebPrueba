package com.sistema.tramites.service;

import com.sistema.tramites.model.Documento;

import java.util.List;

/**
 * CAPA DE SERVICIO de documentos adjuntos.
 * Aplica reglas (solo PDF, tamano maximo) antes de delegar al DAO.
 */
public interface DocumentoServicio {

    /** Tamano maximo permitido por archivo: 10 MB. */
    long TAMANO_MAXIMO = 10L * 1024 * 1024;

    /**
     * Guarda un documento adjunto validando tipo y tamano.
     * @throws IllegalArgumentException si no es PDF o excede el tamano.
     */
    boolean adjuntar(int tramiteId, String nombreArchivo, String tipoMime, byte[] contenido);

    List<Documento> listarPorTramite(int tramiteId);

    Documento descargar(int id);

    boolean eliminar(int id);
}
