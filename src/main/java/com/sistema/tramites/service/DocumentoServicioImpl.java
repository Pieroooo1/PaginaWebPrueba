package com.sistema.tramites.service;

import com.sistema.tramites.dao.DocumentoDAO;
import com.sistema.tramites.dao.DocumentoDAOImpl;
import com.sistema.tramites.model.Documento;

import java.util.List;

/**
 * Implementacion del servicio de documentos.
 * Valida que el archivo sea PDF y no exceda el tamano antes de guardarlo.
 */
public class DocumentoServicioImpl implements DocumentoServicio {

    private final DocumentoDAO documentoDAO;

    public DocumentoServicioImpl() {
        this.documentoDAO = new DocumentoDAOImpl();
    }

    @Override
    public boolean adjuntar(int tramiteId, String nombreArchivo, String tipoMime, byte[] contenido) {
        if (contenido == null || contenido.length == 0) {
            throw new IllegalArgumentException("El archivo esta vacio.");
        }
        if (contenido.length > TAMANO_MAXIMO) {
            throw new IllegalArgumentException("El archivo supera el tamano maximo de 10 MB.");
        }
        // Solo se aceptan PDF (por tipo MIME o por extension).
        boolean esPdf = "application/pdf".equalsIgnoreCase(tipoMime)
                || (nombreArchivo != null && nombreArchivo.toLowerCase().endsWith(".pdf"));
        if (!esPdf) {
            throw new IllegalArgumentException("Solo se permiten archivos PDF.");
        }

        Documento d = new Documento();
        d.setTramiteId(tramiteId);
        d.setNombreArchivo(limpiarNombre(nombreArchivo));
        d.setTipoMime("application/pdf");
        d.setTamanoBytes(contenido.length);
        d.setContenido(contenido);

        return documentoDAO.guardar(d);
    }

    @Override
    public List<Documento> listarPorTramite(int tramiteId) {
        return documentoDAO.listarPorTramite(tramiteId);
    }

    @Override
    public Documento descargar(int id) {
        return documentoDAO.obtenerConContenido(id);
    }

    @Override
    public boolean eliminar(int id) {
        return documentoDAO.eliminar(id);
    }

    /** Quita rutas y caracteres raros del nombre del archivo. */
    private String limpiarNombre(String nombre) {
        if (nombre == null) return "documento.pdf";
        // Se queda solo con el nombre del archivo, sin carpetas.
        nombre = nombre.replaceAll("^.*[\\\\/]", "");
        return nombre.isEmpty() ? "documento.pdf" : nombre;
    }
}
