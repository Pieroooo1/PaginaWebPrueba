package com.sistema.tramites.model;

import java.util.Arrays;
import java.util.List;

/**
 * Tramite concreto: TRASLADO de un grado o titulo a otra institucion.
 * Hereda de Tramite y agrega la institucion de destino.
 */
public class Traslado extends Tramite {

    private String institucionDestino;

    public Traslado() {
        super();
    }

    @Override
    public String getTipo() {
        return "TRASLADO";
    }

    @Override
    public List<String> getRequisitos() {
        return Arrays.asList(
                "Solicitud de traslado firmada por el solicitante",
                "Copia del DNI del solicitante",
                "Constancia de no adeudar a la institucion",
                "Carta de aceptacion de la institucion de destino",
                "Comprobante de pago por derecho de traslado"
        );
    }

    public String getInstitucionDestino() { return institucionDestino; }
    public void setInstitucionDestino(String institucionDestino) { this.institucionDestino = institucionDestino; }
}
