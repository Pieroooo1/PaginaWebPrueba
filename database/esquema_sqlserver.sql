-- ============================================================
--  ESQUEMA DE BASE DE DATOS - SQL SERVER
--  Sistema de Gestion y Automatizacion de Tramites
--  EESPP Lamas
-- ============================================================
--  Ejecutar en SQL Server Management Studio (SSMS)
-- ============================================================

-- 1) Crear la base de datos (si no existe)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'tramites_eespp')
BEGIN
    CREATE DATABASE tramites_eespp;
END
GO

USE tramites_eespp;
GO

-- ============================================================
-- 2) Tabla USUARIO (autenticacion de administradores)
-- ============================================================
IF OBJECT_ID('dbo.Usuario', 'U') IS NOT NULL
    DROP TABLE dbo.Usuario;
GO

CREATE TABLE dbo.Usuario (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    usuario     NVARCHAR(50)  NOT NULL UNIQUE,
    clave       NVARCHAR(255) NOT NULL,
    nombre      NVARCHAR(120) NOT NULL,
    rol         NVARCHAR(30)  NOT NULL DEFAULT 'ADMINISTRADOR',
    activo      BIT           NOT NULL DEFAULT 1,
    creado_en   DATETIME      NOT NULL DEFAULT GETDATE()
);
GO

-- Usuario administrador por defecto (usuario: admin / clave: admin)
-- La clave se guarda CIFRADA con BCrypt (no en texto plano).
INSERT INTO dbo.Usuario (usuario, clave, nombre, rol)
VALUES ('admin', '$2a$12$QCpF7mYEKHwpxd2xGP52judIPSWY2KS9x.CCGUkoz1hO1VvkFD.Ou',
        'Administrador del Sistema', 'ADMINISTRADOR');
GO

-- ============================================================
-- 3) Tabla TRAMITE (duplicados y traslados)
-- ============================================================
IF OBJECT_ID('dbo.Tramite', 'U') IS NOT NULL
    DROP TABLE dbo.Tramite;
GO

CREATE TABLE dbo.Tramite (
    id                  INT IDENTITY(1,1) PRIMARY KEY,
    codigo              NVARCHAR(30)  NOT NULL UNIQUE,
    tipo                NVARCHAR(20)  NOT NULL,   -- 'DUPLICADO' o 'TRASLADO'
    estado              NVARCHAR(20)  NOT NULL DEFAULT 'PENDIENTE',
                                                 -- PENDIENTE / EN_PROCESO / APROBADO / RECHAZADO / FINALIZADO
    solicitante_nombre  NVARCHAR(120) NOT NULL,
    solicitante_dni     NVARCHAR(15)  NOT NULL,
    fecha_solicitud     DATETIME      NOT NULL DEFAULT GETDATE(),
    observaciones       NVARCHAR(400) NULL,
    -- Campos especificos por tipo de tramite:
    motivo_duplicado    NVARCHAR(200) NULL,       -- solo DUPLICADO
    institucion_destino NVARCHAR(150) NULL        -- solo TRASLADO
);
GO

-- Datos de prueba para que los contadores del dashboard muestren valores reales
INSERT INTO dbo.Tramite (codigo, tipo, estado, solicitante_nombre, solicitante_dni, motivo_duplicado, institucion_destino)
VALUES
('DUP-2026-0001', 'DUPLICADO', 'PENDIENTE',  'Maria Lopez Ramirez',   '45678912', 'Perdida del titulo original', NULL),
('DUP-2026-0002', 'DUPLICADO', 'EN_PROCESO', 'Carlos Diaz Vela',      '40123456', 'Deterioro del documento',     NULL),
('DUP-2026-0003', 'DUPLICADO', 'APROBADO',   'Ana Torres Saavedra',   '47891234', 'Robo del titulo',             NULL),
('TRA-2026-0001', 'TRASLADO',  'PENDIENTE',  'Jose Vargas Mendoza',   '46555888', NULL, 'IESPP Tarapoto'),
('TRA-2026-0002', 'TRASLADO',  'FINALIZADO', 'Lucia Reyes Campos',    '43219876', NULL, 'EESPP San Martin'),
('TRA-2026-0003', 'TRASLADO',  'RECHAZADO',  'Pedro Quispe Huaman',   '42198765', NULL, 'IESPP Moyobamba'),
('DUP-2026-0004', 'DUPLICADO', 'PENDIENTE',  'Rosa Flores Buchelli', '48765432', 'Extravio del documento',      NULL);
GO

PRINT 'Base de datos tramites_eespp creada e inicializada correctamente.';
GO

-- ============================================================
-- 4) Tabla DOCUMENTO (archivos PDF adjuntos a cada tramite)
-- ============================================================
IF OBJECT_ID('dbo.Documento', 'U') IS NOT NULL
    DROP TABLE dbo.Documento;
GO

CREATE TABLE dbo.Documento (
    id              INT IDENTITY(1,1) PRIMARY KEY,
    tramite_id      INT           NOT NULL,
    nombre_archivo  NVARCHAR(255) NOT NULL,
    tipo_mime       NVARCHAR(100) NOT NULL DEFAULT 'application/pdf',
    tamano_bytes    BIGINT        NOT NULL DEFAULT 0,
    contenido       VARBINARY(MAX) NOT NULL,   -- el PDF se guarda dentro de la BD
    fecha_subida    DATETIME      NOT NULL DEFAULT GETDATE(),
    CONSTRAINT FK_Documento_Tramite FOREIGN KEY (tramite_id)
        REFERENCES dbo.Tramite(id) ON DELETE CASCADE
);
GO

PRINT 'Tabla Documento creada correctamente.';
GO
