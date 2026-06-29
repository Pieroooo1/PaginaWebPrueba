package com.sistema.tramites.dao;

import com.sistema.tramites.config.ConexionDB;
import com.sistema.tramites.model.Documento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion DAO de documentos. El contenido del PDF se guarda como
 * VARBINARY(MAX) dentro de la base de datos (autocontenido, sin rutas de archivos).
 */
public class DocumentoDAOImpl implements DocumentoDAO {

    @Override
    public boolean guardar(Documento d) {
        String sql = "INSERT INTO Documento "
                   + "(tramite_id, nombre_archivo, tipo_mime, tamano_bytes, contenido) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getTramiteId());
            ps.setString(2, d.getNombreArchivo());
            ps.setString(3, d.getTipoMime());
            ps.setLong(4, d.getTamanoBytes());
            ps.setBytes(5, d.getContenido());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al guardar documento: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Documento> listarPorTramite(int tramiteId) {
        List<Documento> lista = new ArrayList<>();
        // No se trae 'contenido' aqui (seria pesado); solo metadatos.
        String sql = "SELECT id, tramite_id, nombre_archivo, tipo_mime, tamano_bytes, fecha_subida "
                   + "FROM Documento WHERE tramite_id = ? ORDER BY fecha_subida DESC";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tramiteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Documento d = new Documento();
                    d.setId(rs.getInt("id"));
                    d.setTramiteId(rs.getInt("tramite_id"));
                    d.setNombreArchivo(rs.getString("nombre_archivo"));
                    d.setTipoMime(rs.getString("tipo_mime"));
                    d.setTamanoBytes(rs.getLong("tamano_bytes"));
                    d.setFechaSubida(rs.getTimestamp("fecha_subida"));
                    lista.add(d);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar documentos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Documento obtenerConContenido(int id) {
        String sql = "SELECT id, tramite_id, nombre_archivo, tipo_mime, tamano_bytes, contenido "
                   + "FROM Documento WHERE id = ?";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Documento d = new Documento();
                    d.setId(rs.getInt("id"));
                    d.setTramiteId(rs.getInt("tramite_id"));
                    d.setNombreArchivo(rs.getString("nombre_archivo"));
                    d.setTipoMime(rs.getString("tipo_mime"));
                    d.setTamanoBytes(rs.getLong("tamano_bytes"));
                    d.setContenido(rs.getBytes("contenido"));
                    return d;
                }
            }
        } catch (Exception e) {
            System.err.println("Error al obtener documento: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM Documento WHERE id = ?";
        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error al eliminar documento: " + e.getMessage());
            return false;
        }
    }

    @Override
    public int contarPorTramite(int tramiteId) {
        String sql = "SELECT COUNT(*) FROM Documento WHERE tramite_id = ?";
        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tramiteId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println("Error al contar documentos: " + e.getMessage());
        }
        return 0;
    }
}
