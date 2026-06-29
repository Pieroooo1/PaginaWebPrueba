package com.sistema.tramites.strategy;

import com.sistema.tramites.config.ConexionDB;
import com.sistema.tramites.model.Usuario;
import com.sistema.tramites.util.SeguridadPassword;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Estrategia concreta de autenticacion para el rol ADMINISTRADOR.
 *
 * PATRON: Strategy (clase concreta que implementa EstrategiaAuth).
 *
 * Logica:
 *  1) Busca el usuario en la BD y compara la contrasena con BCrypt
 *     (la BD guarda el hash, nunca la contrasena en texto plano).
 *  2) Si la base de datos aun no esta disponible, usa un respaldo local
 *     con admin / admin para no bloquear el desarrollo.
 */
public class AuthAdministrador implements EstrategiaAuth {

    @Override
    public Usuario autenticar(String usuario, String clave) {
        if (usuario == null || clave == null
                || usuario.trim().isEmpty() || clave.trim().isEmpty()) {
            return null;
        }
        usuario = usuario.trim();

        // 1) Validacion contra la base de datos (trae el HASH, no compara en SQL)
        String sql = "SELECT id, usuario, clave, nombre, rol "
                   + "FROM Usuario "
                   + "WHERE usuario = ? AND activo = 1 AND rol = 'ADMINISTRADOR'";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashGuardado = rs.getString("clave");
                    // La comparacion segura la hace BCrypt.
                    if (SeguridadPassword.verificar(clave, hashGuardado)) {
                        Usuario u = new Usuario();
                        u.setId(rs.getInt("id"));
                        u.setUsuario(rs.getString("usuario"));
                        u.setNombre(rs.getString("nombre"));
                        u.setRol(rs.getString("rol"));
                        return u;
                    }
                }
                return null;  // usuario no existe o clave incorrecta
            }

        } catch (Exception e) {
            // 2) Respaldo: la BD no esta disponible todavia.
            System.err.println("BD no disponible, usando respaldo local: " + e.getMessage());
            if ("admin".equals(usuario) && "admin".equals(clave)) {
                Usuario u = new Usuario();
                u.setId(0);
                u.setUsuario("admin");
                u.setNombre("Administrador del Sistema");
                u.setRol("ADMINISTRADOR");
                return u;
            }
            return null;
        }
    }
}
