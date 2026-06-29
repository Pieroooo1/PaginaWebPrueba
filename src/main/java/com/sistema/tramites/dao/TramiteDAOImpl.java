package com.sistema.tramites.dao;

import com.sistema.tramites.config.ConexionDB;
import com.sistema.tramites.factory.TramiteFactory;
import com.sistema.tramites.model.Duplicado;
import com.sistema.tramites.model.Tramite;
import com.sistema.tramites.model.Traslado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementacion concreta del DAO de tramites.
 * Usa la conexion unica de ConexionDB (Singleton) para ejecutar las consultas
 * reales en SQL Server y devolver datos al sistema.
 */
public class TramiteDAOImpl implements TramiteDAO {

    @Override
    public int contarPorEstado(String estado) {
        return contar("SELECT COUNT(*) FROM Tramite WHERE estado = ?", estado);
    }

    @Override
    public int contarPorTipo(String tipo) {
        return contar("SELECT COUNT(*) FROM Tramite WHERE tipo = ?", tipo);
    }

    @Override
    public int contarTotal() {
        return contar("SELECT COUNT(*) FROM Tramite", null);
    }

    /** Metodo auxiliar reutilizable para todas las consultas de conteo. */
    private int contar(String sql, String parametro) {
        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (parametro != null) {
                ps.setString(1, parametro);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al contar tramites: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public Map<String, Integer> obtenerEstadisticas() {
        // LinkedHashMap mantiene el orden para mostrarlo ordenado.
        Map<String, Integer> stats = new LinkedHashMap<>();
        stats.put("total", 0);
        stats.put("duplicados", 0);
        stats.put("traslados", 0);
        stats.put("pendientes", 0);
        stats.put("enProceso", 0);
        stats.put("aprobados", 0);
        stats.put("rechazados", 0);
        stats.put("finalizados", 0);

        // UNA sola consulta agrupada en vez de 8 consultas separadas.
        String sql = "SELECT tipo, estado, COUNT(*) AS n "
                   + "FROM Tramite GROUP BY tipo, estado";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tipo   = rs.getString("tipo");
                String estado = rs.getString("estado");
                int n         = rs.getInt("n");

                stats.merge("total", n, Integer::sum);

                if ("DUPLICADO".equalsIgnoreCase(tipo)) {
                    stats.merge("duplicados", n, Integer::sum);
                } else if ("TRASLADO".equalsIgnoreCase(tipo)) {
                    stats.merge("traslados", n, Integer::sum);
                }

                if (estado != null) {
                    switch (estado.toUpperCase()) {
                        case "PENDIENTE":  stats.merge("pendientes", n, Integer::sum); break;
                        case "EN_PROCESO": stats.merge("enProceso", n, Integer::sum); break;
                        case "APROBADO":   stats.merge("aprobados", n, Integer::sum); break;
                        case "RECHAZADO":  stats.merge("rechazados", n, Integer::sum); break;
                        case "FINALIZADO": stats.merge("finalizados", n, Integer::sum); break;
                        default: break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al obtener estadisticas: " + e.getMessage());
        }
        return stats;
    }

    @Override
    public List<Tramite> listarRecientes(int limite) {
        List<Tramite> lista = new ArrayList<>();
        String sql = "SELECT TOP (?) id, codigo, tipo, estado, solicitante_nombre, "
                   + "solicitante_dni, fecha_solicitud, observaciones, "
                   + "motivo_duplicado, institucion_destino "
                   + "FROM Tramite ORDER BY fecha_solicitud DESC";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar tramites recientes: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Tramite> listarPorTipo(String tipo) {
        List<Tramite> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, tipo, estado, solicitante_nombre, "
                   + "solicitante_dni, fecha_solicitud, observaciones, "
                   + "motivo_duplicado, institucion_destino "
                   + "FROM Tramite WHERE tipo = ? ORDER BY fecha_solicitud DESC";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tipo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar tramites por tipo: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Tramite> listarTodos() {
        List<Tramite> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, tipo, estado, solicitante_nombre, "
                   + "solicitante_dni, fecha_solicitud, observaciones, "
                   + "motivo_duplicado, institucion_destino "
                   + "FROM Tramite ORDER BY fecha_solicitud DESC";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (Exception e) {
            System.err.println("Error al listar todos los tramites: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Tramite buscarPorId(int id) {
        String sql = "SELECT id, codigo, tipo, estado, solicitante_nombre, "
                   + "solicitante_dni, fecha_solicitud, observaciones, "
                   + "motivo_duplicado, institucion_destino "
                   + "FROM Tramite WHERE id = ?";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al buscar tramite por id: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean actualizarEstado(int id, String nuevoEstado) {
        String sql = "UPDATE Tramite SET estado = ? WHERE id = ?";
        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al actualizar estado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String generarCodigo(String tipo) {
        String prefijo = "TRASLADO".equalsIgnoreCase(tipo) ? "TRA" : "DUP";
        int anio = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        int correlativo = 1;

        String sql = "SELECT COUNT(*) FROM Tramite "
                   + "WHERE tipo = ? AND YEAR(fecha_solicitud) = YEAR(GETDATE())";
        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tipo.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    correlativo = rs.getInt(1) + 1;
                }
            }
        } catch (Exception e) {
            System.err.println("Error al generar codigo: " + e.getMessage());
        }
        // Ej. DUP-2026-0005
        return String.format("%s-%d-%04d", prefijo, anio, correlativo);
    }

    /** Convierte la fila actual del ResultSet en el objeto Tramite concreto. */
    private Tramite mapear(ResultSet rs) throws java.sql.SQLException {
        String tipo = rs.getString("tipo");

        // Se usa la fabrica (Factory Method) para crear el objeto correcto.
        Tramite t = TramiteFactory.crearTramite(tipo);
        t.setId(rs.getInt("id"));
        t.setCodigo(rs.getString("codigo"));
        t.setEstado(rs.getString("estado"));
        t.setSolicitanteNombre(rs.getString("solicitante_nombre"));
        t.setSolicitanteDni(rs.getString("solicitante_dni"));
        t.setFechaSolicitud(rs.getTimestamp("fecha_solicitud"));
        t.setObservaciones(rs.getString("observaciones"));

        if (t instanceof Duplicado) {
            ((Duplicado) t).setMotivoDuplicado(rs.getString("motivo_duplicado"));
        } else if (t instanceof Traslado) {
            ((Traslado) t).setInstitucionDestino(rs.getString("institucion_destino"));
        }
        return t;
    }

    @Override
    public boolean registrar(Tramite tramite) {
        String sql = "INSERT INTO Tramite "
                   + "(codigo, tipo, estado, solicitante_nombre, solicitante_dni, "
                   + " observaciones, motivo_duplicado, institucion_destino) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tramite.getCodigo());
            ps.setString(2, tramite.getTipo());
            ps.setString(3, tramite.getEstado());
            ps.setString(4, tramite.getSolicitanteNombre());
            ps.setString(5, tramite.getSolicitanteDni());
            ps.setString(6, tramite.getObservaciones());

            // Campos especificos segun el tipo concreto
            if (tramite instanceof Duplicado) {
                ps.setString(7, ((Duplicado) tramite).getMotivoDuplicado());
                ps.setNull(8, java.sql.Types.NVARCHAR);
            } else if (tramite instanceof Traslado) {
                ps.setNull(7, java.sql.Types.NVARCHAR);
                ps.setString(8, ((Traslado) tramite).getInstitucionDestino());
            } else {
                ps.setNull(7, java.sql.Types.NVARCHAR);
                ps.setNull(8, java.sql.Types.NVARCHAR);
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al registrar tramite: " + e.getMessage());
            return false;
        }
    }
}
