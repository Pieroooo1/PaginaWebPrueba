package com.sistema.tramites.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Maneja la conexion a la base de datos SQL Server.
 *
 * PATRON: Singleton.
 * Existe una unica instancia que administra un POOL de conexiones (HikariCP).
 * En lugar de abrir y cerrar una conexion nueva en cada consulta (lo que
 * consume mucha memoria y CPU), el pool mantiene un grupo de conexiones listas
 * y las reutiliza. Cada DAO pide una al pool y, al cerrarla con try-with-resources,
 * la conexion REGRESA al pool en vez de destruirse.
 *
 * Uso (sin cambios para los DAO):
 *   try (Connection con = ConexionDB.getInstancia().getConexion()) { ... }
 */
public class ConexionDB {

    // --- Datos de conexion. Ajusta segun tu servidor SQL Server ---
    // Si usas SQL Server Express, suele ser: "localhost\\SQLEXPRESS"
    private static final String SERVIDOR = "localhost";
    private static final int    PUERTO   = 1433;
    private static final String BD       = "tramites_eespp";

    // ============================================================
    //  ELIGE EL TIPO DE AUTENTICACION
    //  true  = Autenticacion de Windows (NO requiere usuario/contrasena)
    //  false = Autenticacion de SQL Server (usa USUARIO y CLAVE de abajo)
    // ============================================================
    private static final boolean USAR_WINDOWS_AUTH = false;

    // Solo se usan si USAR_WINDOWS_AUTH = false
    private static final String USUARIO = "sa";
    private static final String CLAVE   = "piero150405";

    private static final String URL_BASE =
            "jdbc:sqlserver://" + SERVIDOR + ":" + PUERTO + ";"
            + "databaseName=" + BD + ";"
            + "encrypt=true;trustServerCertificate=true;";

    // La unica instancia (patron Singleton)
    private static ConexionDB instancia;

    // El pool de conexiones (se crea una sola vez)
    private final HikariDataSource dataSource;

    // Constructor PRIVADO: nadie fuera de esta clase puede crear instancias.
    private ConexionDB() {
        HikariConfig config = new HikariConfig();

        // Indica explicitamente el driver. Necesario en apps web para que
        // HikariCP lo localice y registre correctamente.
        config.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

        String url = URL_BASE + (USAR_WINDOWS_AUTH ? "integratedSecurity=true;" : "");
        config.setJdbcUrl(url);
        if (!USAR_WINDOWS_AUTH) {
            config.setUsername(USUARIO);
            config.setPassword(CLAVE);
        }

        // Parametros del pool: valores moderados para no consumir recursos de mas.
        config.setPoolName("TramitesPool");
        config.setMaximumPoolSize(10);          // maximo de conexiones simultaneas
        config.setMinimumIdle(2);               // conexiones listas en reposo
        config.setConnectionTimeout(10000);     // 10 s esperando una conexion
        config.setIdleTimeout(60000);           // cierra conexiones ociosas tras 60 s
        config.setMaxLifetime(1800000);         // recicla conexiones cada 30 min
        // No fallar al arrancar si la BD aun no esta lista (permite el respaldo de login).
        config.setInitializationFailTimeout(-1);

        this.dataSource = new HikariDataSource(config);
    }

    /**
     * Punto de acceso global a la instancia unica.
     * synchronized evita que dos hilos creen el pool al mismo tiempo.
     */
    public static synchronized ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    /**
     * Entrega una conexion del pool. Al cerrarla (try-with-resources)
     * la conexion vuelve al pool automaticamente.
     */
    public Connection getConexion() throws SQLException {
        return dataSource.getConnection();
    }

    /** Cierra el pool por completo (util al apagar la aplicacion). */
    public void cerrarPool() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}
