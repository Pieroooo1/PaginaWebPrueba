package com.sistema.tramites.service;

import com.sistema.tramites.dao.TramiteDAO;
import com.sistema.tramites.dao.TramiteDAOImpl;
import com.sistema.tramites.factory.TramiteFactory;
import com.sistema.tramites.model.Duplicado;
import com.sistema.tramites.model.Tramite;
import com.sistema.tramites.model.Traslado;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Implementacion de la capa de servicio de tramites.
 * Orquesta la fabrica (Factory) y el DAO, y aplica las reglas de negocio.
 */
public class TramiteServicioImpl implements TramiteServicio {

    private final TramiteDAO tramiteDAO;

    public TramiteServicioImpl() {
        this.tramiteDAO = new TramiteDAOImpl();
    }

    @Override
    public Tramite registrarDuplicado(String nombre, String dni, String motivo, String observaciones) {
        validarComunes(nombre, dni);
        if (esVacio(motivo)) {
            throw new IllegalArgumentException("Debes indicar el motivo del duplicado.");
        }

        Duplicado dup = (Duplicado) TramiteFactory.crearTramite("DUPLICADO");
        dup.setCodigo(tramiteDAO.generarCodigo("DUPLICADO"));
        dup.setSolicitanteNombre(nombre.trim());
        dup.setSolicitanteDni(dni.trim());
        dup.setMotivoDuplicado(motivo.trim());
        dup.setObservaciones(esVacio(observaciones) ? null : observaciones.trim());

        return tramiteDAO.registrar(dup) ? dup : null;
    }

    @Override
    public Tramite registrarTraslado(String nombre, String dni, String institucion, String observaciones) {
        validarComunes(nombre, dni);
        if (esVacio(institucion)) {
            throw new IllegalArgumentException("Debes indicar la institucion de destino.");
        }

        Traslado tra = (Traslado) TramiteFactory.crearTramite("TRASLADO");
        tra.setCodigo(tramiteDAO.generarCodigo("TRASLADO"));
        tra.setSolicitanteNombre(nombre.trim());
        tra.setSolicitanteDni(dni.trim());
        tra.setInstitucionDestino(institucion.trim());
        tra.setObservaciones(esVacio(observaciones) ? null : observaciones.trim());

        return tramiteDAO.registrar(tra) ? tra : null;
    }

    @Override
    public List<Tramite> listarPorTipo(String tipo) {
        return tramiteDAO.listarPorTipo(tipo);
    }

    @Override
    public List<Tramite> listarTodos() {
        return tramiteDAO.listarTodos();
    }

    @Override
    public List<Tramite> listarPorEstado(String estado) {
        List<Tramite> todos = tramiteDAO.listarTodos();
        if (esVacio(estado)) {
            return todos;
        }
        todos.removeIf(t -> !estado.equalsIgnoreCase(t.getEstado()));
        return todos;
    }

    @Override
    public Tramite buscarPorId(int id) {
        return tramiteDAO.buscarPorId(id);
    }

    @Override
    public boolean cambiarEstado(int id, String nuevoEstado) {
        if (!esEstadoValido(nuevoEstado)) {
            throw new IllegalArgumentException("Estado no valido: " + nuevoEstado);
        }
        return tramiteDAO.actualizarEstado(id, nuevoEstado.toUpperCase());
    }

    @Override
    public Map<String, Integer> obtenerEstadisticas() {
        return tramiteDAO.obtenerEstadisticas();
    }

    @Override
    public List<Tramite> listarRecientes(int limite) {
        return tramiteDAO.listarRecientes(limite);
    }

    @Override
    public String codigoSugerido(String tipo) {
        return tramiteDAO.generarCodigo(tipo);
    }

    // ----------------- Reglas de validacion -----------------

    private void validarComunes(String nombre, String dni) {
        if (esVacio(nombre)) {
            throw new IllegalArgumentException("El nombre del solicitante es obligatorio.");
        }
        if (esVacio(dni)) {
            throw new IllegalArgumentException("El DNI es obligatorio.");
        }
        // DNI peruano: exactamente 8 digitos.
        if (!dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener 8 digitos numericos.");
        }
    }

    private boolean esEstadoValido(String estado) {
        if (estado == null) return false;
        return Arrays.asList(ESTADOS).contains(estado.toUpperCase());
    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
