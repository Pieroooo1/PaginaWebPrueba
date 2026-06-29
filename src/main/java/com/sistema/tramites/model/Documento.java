package com.sistema.tramites.model;

import java.util.Date;

/**
 * Representa un archivo (PDF) adjunto a un tramite/expediente.
 * El contenido binario solo se carga cuando se necesita descargar.
 */
public class Documento {

    private int id;
    private int tramiteId;
    private String nombreArchivo;
    private String tipoMime;
    private long tamanoBytes;
    private byte[] contenido;     // solo se llena al descargar
    private Date fechaSubida;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTramiteId() { return tramiteId; }
    public void setTramiteId(int tramiteId) { this.tramiteId = tramiteId; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getTipoMime() { return tipoMime; }
    public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }

    public long getTamanoBytes() { return tamanoBytes; }
    public void setTamanoBytes(long tamanoBytes) { this.tamanoBytes = tamanoBytes; }

    public byte[] getContenido() { return contenido; }
    public void setContenido(byte[] contenido) { this.contenido = contenido; }

    public Date getFechaSubida() { return fechaSubida; }
    public void setFechaSubida(Date fechaSubida) { this.fechaSubida = fechaSubida; }

    /** Tamano legible para mostrar en la vista (KB / MB). */
    public String getTamanoLegible() {
        if (tamanoBytes < 1024) return tamanoBytes + " B";
        if (tamanoBytes < 1024 * 1024) return String.format("%.1f KB", tamanoBytes / 1024.0);
        return String.format("%.1f MB", tamanoBytes / (1024.0 * 1024));
    }
}
