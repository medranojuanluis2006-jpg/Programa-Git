# Plan de trabajo - Módulo JDBC de catálogo

## Objetivo

Construir un módulo Java de consola que gestione el catálogo de bolsos de Rocca Bags con operaciones CRUD, JDBC y PostgreSQL. La tabla usada es `public.products`, definida por el esquema SQL del proyecto.

## Tecnologías y criterios

- Java 17, Maven, JDBC y controlador PostgreSQL.
- PostgreSQL/Supabase como base de datos del proyecto.
- Variables de entorno para URL, usuario y contraseña.
- Nombres Java: paquetes en minúscula, clases en UpperCamelCase, métodos y variables en lowerCamelCase, constantes en MAYÚSCULAS.
- Consultas con parámetros, recursos JDBC con `try-with-resources` y validación en la capa de servicio.

## Actividades estimadas

| Actividad | Horas |
| --- | ---: |
| Revisar el modelo de datos y delimitar el CRUD de productos | 10 |
| Definir arquitectura, paquetes y reglas de codificación | 8 |
| Preparar Maven, controlador JDBC y conexión segura | 12 |
| Implementar modelo y mapeo de productos | 10 |
| Implementar consultas y operaciones CRUD con JDBC | 24 |
| Implementar servicio, validaciones y menú de consola | 14 |
| Integrar el esquema existente y documentar configuración | 8 |
| Revisar cambios, versionar y preparar el paquete de entrega | 10 |
| **Total estimado** | **96** |

## Resultado previsto

Una carpeta Maven ejecutable que conecta con la tabla de productos mediante JDBC, una guía de configuración y un paquete ZIP con el código fuente y el enlace al repositorio.
