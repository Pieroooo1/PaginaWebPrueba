package com.sistema.tramites.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Utilidad para el manejo seguro de contrasenas con BCrypt.
 *
 * BCrypt aplica un "hash" con sal aleatoria: la misma contrasena genera
 * hashes distintos cada vez, y es practicamente imposible revertirlo.
 * Nunca se guarda la contrasena en texto plano.
 */
public final class SeguridadPassword {

    // Factor de costo: a mayor numero, mas seguro pero mas lento. 12 es un buen balance.
    private static final int COSTO = 12;

    private SeguridadPassword() { }

    /** Cifra una contrasena en texto plano y devuelve el hash para guardar en la BD. */
    public static String cifrar(String clavePlana) {
        return BCrypt.hashpw(clavePlana, BCrypt.gensalt(COSTO));
    }

    /**
     * Verifica si una contrasena en texto plano corresponde a un hash guardado.
     *
     * @param clavePlana lo que escribio el usuario
     * @param hash       el valor guardado en la BD
     * @return true si coinciden
     */
    public static boolean verificar(String clavePlana, String hash) {
        if (clavePlana == null || hash == null || hash.isEmpty()) {
            return false;
        }
        try {
            return BCrypt.checkpw(clavePlana, hash);
        } catch (IllegalArgumentException e) {
            // El hash guardado no tiene formato BCrypt valido.
            return false;
        }
    }
}
