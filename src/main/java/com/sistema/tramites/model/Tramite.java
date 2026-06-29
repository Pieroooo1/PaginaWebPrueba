package com.sistema.tramites.model;

import java.util.Date;
import java.util.List;

/**
 * Clase abstracta base de todo tramite.
 *
 * Define las propiedades y comportamientos COMUNES a cualquier tramite
 * (codigo, estado, solicitante, fecha...). No se puede instanciar directamente:
 * siempre se crea un Duplicado o un Traslado.
 *
 * Los metodos abstractos getTipo() y getRequisitos() obligan a cada subclase
 * a definir su propio comportamiento (polimorfismo).
 */
public abstract class Tramite {

    protected int id;
    protected String codigo;
    protected String estado;             // PENDIENTE, EN_PROCESO, APROBADO, RECHAZADO, FINALIZADO
    protected String solicitanteNombre;
    protected String solicitanteDni;
    protected Date fechaSolicitud;
    protected String observaciones;

    protected Tramite() {
        this.estado = "PENDIENTE";
    }

    /** Cada tipo de tramite devuelve su etiqueta: "DUPLICADO" o "TRASLADO". */
    public abstract String getTipo();

    /** Cada tipo de tramite define sus propios requisitos para iniciarse. */
    public abstract List<String> getRequisitos();

    // --- Getters y setters comunes ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getSolicitanteNombre() { return solicitanteNombre; }
    public void setSolicitanteNombre(String solicitanteNombre) { this.solicitanteNombre = solicitanteNombre; }

    public String getSolicitanteDni() { return solicitanteDni; }
    public void setSolicitanteDni(String solicitanteDni) { this.solicitanteDni = solicitanteDni; }

    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
