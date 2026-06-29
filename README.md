# Sistema de Gestion y Automatizacion de Tramites - EESPP Lamas

Aplicacion web (Java + JSP/Servlets) para gestionar **duplicados** y **traslados**
de grados y titulos de la Escuela de Educacion Superior Pedagogica Publica de Lamas.

## Arquitectura

Patron **MVC** con capas y patrones de diseno:

```
Vista (JSP)  ->  Controlador (Servlets)  ->  Servicio  ->  DAO  ->  Base de datos
```

- **Singleton** + pool HikariCP: `config/ConexionDB`
- **Strategy**: `strategy/EstrategiaAuth`, `AuthAdministrador`
- **Factory Method**: `factory/TramiteFactory`
- **DAO**: `dao/` (acceso a datos)
- **Capa de Servicio**: `service/` (logica de negocio y validaciones)

## Funcionalidades

- Login seguro con contrasenas cifradas con **BCrypt**.
- Registro de **duplicados** y **traslados** con codigo automatico (DUP-2026-XXXX / TRA-2026-XXXX).
- **Expedientes**: listado, filtros por estado y cambio de estado.
- **Detalle de expediente** con **adjuntos PDF** (subir / ver), guardados en la BD.
- **Reportes** con graficos por estado y por tipo.
- Interfaz con **barra lateral** y diseno institucional responsivo.

## Requisitos

- JDK 11+
- Apache Maven
- SQL Server (Express o superior)
- Servidor de aplicaciones con Servlets 4.0 (Tomcat 9 / GlassFish)

## Puesta en marcha

1. **Base de datos**: ejecuta `database/esquema_sqlserver.sql` en SQL Server.
   Crea la BD `tramites_eespp`, las tablas (incluida `Documento`) y el usuario admin.

2. **Conexion**: en `src/main/java/com/sistema/tramites/config/ConexionDB.java`
   ajusta `SERVIDOR`, `USUARIO`, `CLAVE` y el interruptor `USAR_WINDOWS_AUTH`
   (true = autenticacion Windows, false = usuario/clave de SQL Server).

3. **Compilar**: `mvn clean package` (descarga las dependencias, incluida jBCrypt).

4. **Desplegar** el `.war` en Tomcat/GlassFish y abrir la aplicacion.

## Acceso por defecto

- Usuario: `admin`
- Clave: `admin`

> La clave se guarda **cifrada con BCrypt** en la base de datos, nunca en texto plano.
> Si la BD no esta disponible, hay un acceso de respaldo admin/admin solo para desarrollo.

## Seguridad

- Contrasenas con hash BCrypt (`util/SeguridadPassword`).
- Consultas con `PreparedStatement` (proteccion contra inyeccion SQL).
- Validaciones de negocio en la capa de servicio (DNI de 8 digitos, estados validos,
  solo archivos PDF de hasta 10 MB).

> Nota: antes de una entrega final, mueve la clave de la BD fuera del codigo
> (a un archivo de propiedades) y cambia la contrasena del admin.
