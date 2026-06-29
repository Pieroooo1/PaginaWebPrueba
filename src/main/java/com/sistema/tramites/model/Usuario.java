package com.sistema.tramites.model;

/**
 * Representa al usuario autenticado en el sistema.
 * Se guarda en la sesion HTTP tras un login correcto.
 */
public class Usuario {

    private int id;
    private String usuario;
    private String nombre;
    private String rol;

    public Usuario() {
    }

    public Usuario(int id, String usuario, String nombre, String rol) {
        this.id = id;
        this.usuario = usuario;
        this.nombre = nombre;
        this.rol = rol;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
