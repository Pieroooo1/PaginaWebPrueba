package com.sistema.tramites.model;

import java.util.Arrays;
import java.util.List;

/**
 * Tramite concreto: DUPLICADO de un grado o titulo.
 * Hereda de Tramite y agrega el motivo del duplicado.
 */
public class Duplicado extends Tramite {

    private String motivoDuplicado;   // ej. perdida, robo, deterioro

    public Duplicado() {
        super();
    }

    @Override
    public String getTipo() {
        return "DUPLICADO";
    }

    @Override
    public List<String> getRequisitos() {
        return Arrays.asList(
                "Solicitud dirigida a la Direccion General",
                "Copia del DNI del solicitante",
                "Declaracion jurada del motivo (perdida, robo o deterioro)",
                "Denuncia policial (en caso de robo o perdida)",
                "Comprobante de pago por derecho de duplicado"
        );
    }

    public String getMotivoDuplicado() { return motivoDuplicado; }
    public void setMotivoDuplicado(String motivoDuplicado) { this.motivoDuplicado = motivoDuplicado; }
}
