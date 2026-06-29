package com.sistema.tramites.dao;

import com.sistema.tramites.model.Documento;

import java.util.List;

/**
 * DAO para los documentos PDF adjuntos a los tramites.
 */
public interface DocumentoDAO {

    /** Guarda un documento (con su contenido binario). */
    boolean guardar(Documento documento);

    /** Lista los documentos de un tramite (sin el contenido binario, solo metadatos). */
    List<Documento> listarPorTramite(int tramiteId);

    /** Obtiene un documento con su contenido binario, para descargarlo. */
    Documento obtenerConContenido(int id);

    /** Elimina un documento. */
    boolean eliminar(int id);

    /** Cuenta los documentos de un tramite. */
    int contarPorTramite(int tramiteId);
}
