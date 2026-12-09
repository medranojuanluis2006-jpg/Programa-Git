# Módulo JDBC de catálogo - Rocca Bags

Aplicación de consola en Java 17 para consultar y administrar los productos de `public.products` mediante JDBC y PostgreSQL. El modelo de datos corresponde a la tabla definida en `../../database/supabase-setup.sql`.

## Funcionalidades

- Consultar todos los productos y buscar por identificador.
- Crear, actualizar y eliminar productos.
- Validar campos obligatorios, categorías y precio antes de guardar.
- Usar consultas parametrizadas (`PreparedStatement`) y cerrar recursos con `try-with-resources`.

## Requisitos

- JDK 17 o posterior.
- Maven 3.9 o posterior.
- Acceso de red a una base de datos PostgreSQL con la tabla `public.products`.
- Un usuario de base de datos con permisos para leer y modificar esa tabla.

## Configuración

1. Si todavía no existe la tabla, ejecuta `../../database/supabase-setup.sql` en el SQL Editor del proyecto PostgreSQL/Supabase.
2. Copia `.env.example` como referencia y configura estas variables en el entorno local. No guardes contraseñas en Git ni en el frontend:

   - `JDBC_URL`: URL JDBC de PostgreSQL. Ejemplo de formato: `jdbc:postgresql://<host>:5432/postgres?sslmode=require`.
   - `JDBC_USER`: usuario de base de datos autorizado.
   - `JDBC_PASSWORD`: contraseña de base de datos.

3. En Windows PowerShell, define las variables para la sesión actual:

   ```powershell
   $env:JDBC_URL = "jdbc:postgresql://<host>:5432/postgres?sslmode=require"
   $env:JDBC_USER = "<usuario>"
   $env:JDBC_PASSWORD = "<contraseña>"
   ```

   Sustituye los marcadores por los valores del proyecto. El ejemplo no contiene credenciales reales.

## Compilar y ejecutar

Desde esta carpeta:

```powershell
mvn clean package
mvn exec:java
```

La aplicación muestra un menú para listar, consultar, insertar, actualizar y eliminar productos. El precio se ingresa en pesos colombianos como número, por ejemplo `185000`.

## Estándares de codificación aplicados

- Paquetes en minúscula: `com.roccabags.catalogo`.
- Clases y registros en UpperCamelCase: `CatalogoApplication`, `JdbcProductoDao`, `Producto`.
- Métodos y variables en lowerCamelCase, con nombres descriptivos en español.
- Constantes en MAYÚSCULAS con guion bajo.
- Una responsabilidad por clase: modelo, conexión, repositorio JDBC, servicio y consola.
- `PreparedStatement` para separar datos de las instrucciones SQL.
- `try-with-resources` para cerrar conexiones, consultas y resultados.
- Credenciales tomadas del entorno, excluidas del repositorio.

## Alcance

Este es un módulo académico independiente de consola. No convierte todavía el frontend React en cliente de una API Java. El acceso directo por JDBC requiere un usuario PostgreSQL con permisos; no se deben copiar credenciales privilegiadas al navegador.
