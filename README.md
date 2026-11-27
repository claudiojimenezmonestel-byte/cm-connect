# C&M Connect

Aplicación web académica desarrollada en equipo para gestionar el catálogo de servicios y proyectos de una empresa de ingeniería y dar seguimiento a las solicitudes de contacto.

## Qué incluye

- Catálogo de servicios, proyectos, áreas de especialidad, plantas de ingeniería y clientes o aliados.
- Vistas de administración para gestionar registros, con inicio de sesión y control de acceso por roles.
- Formulario de contacto y gestión del estado de cada solicitud.
- Plantillas Thymeleaf con Bootstrap y textos en español e inglés.

## Mi aporte

Soy Claudio Jiménez Monestel. Participé desde las etapas iniciales del proyecto, tomando la iniciativa en su organización y estructuración mediante la creación de la estructura de carpetas y directorios para organizar los diferentes componentes, documentos y recursos del sistema.

En el área de desarrollo, participé directamente en la programación de la primera parte del sistema y en la implementación de la funcionalidad del formulario de contacto, desarrollando el mecanismo para que las consultas enviadas por los usuarios fueran recibidas mediante correo electrónico.

Adicionalmente, colaboré en la coordinación y planificación del equipo, organizando el tablero de trabajo, dando seguimiento a las métricas de avance, las actividades y los entregables. También participé en la preparación de la demostración funcional del sistema, la integración y unificación del diseño de la presentación y la consolidación de la documentación técnica.

Mi participación abarcó desde la estructuración inicial y el desarrollo de funcionalidades hasta la planificación, coordinación, documentación y presentación del proyecto.

## Tecnologías

Java 17, Spring Boot, Spring Data JPA, Spring Security, Thymeleaf, Bootstrap y MySQL. El proyecto se construye con Maven.

## Cómo ejecutarlo localmente

1. Instalá JDK 17 o compatible, Maven 3.9 o posterior y MySQL 8. Abrí una terminal en la carpeta donde está `pom.xml`.
2. Creá una base local vacía en MySQL.

   ~~~sql
   CREATE DATABASE IF NOT EXISTS cm_connect_demo CHARACTER SET utf8mb4;
   ~~~

3. Usá un usuario local con permisos sobre esa base. Configurá las credenciales en PowerShell y arrancá el proyecto.

   ~~~powershell
   $env:DB_USERNAME = "tu_usuario_local"
   $env:DB_PASSWORD = "tu_clave_local"
   mvn spring-boot:run
   ~~~

   Si tu base usa otro puerto o nombre, configurá también `DB_URL` con la URL JDBC.

4. Abrí [http://localhost:8081/](http://localhost:8081/). Hibernate crea las tablas al arrancar en la base de desarrollo. Para ver registros ficticios en el catálogo, ejecutá `datos-demo.sql` una vez sobre esa misma base después del primer arranque.

El panel administrativo requiere usuarios y roles configurados en la base local. Los datos de ejemplo alimentan el catálogo.

## Integraciones opcionales

La configuración de demostración mantiene desactivados el envío de correo y la carga de imágenes en Firebase. Las solicitudes de contacto se guardan en MySQL.

| Integración | Variables de entorno para activarla |
| --- | --- |
| Firebase Storage | `FIREBASE_ENABLED=true`, `FIREBASE_BUCKET` y `FIREBASE_CREDENTIALS_FILE` con la ruta a tu archivo de credenciales fuera del repositorio. `FIREBASE_STORAGE_PATH` es opcional. |
| Correo SMTP | `MAIL_ENABLED=true`, `MAIL_USERNAME`, `MAIL_PASSWORD` y `MAIL_ADMIN`. Podés configurar `MAIL_HOST` y `MAIL_PORT` si tu proveedor utiliza valores diferentes. |

## English summary

C&M Connect is a team-built academic web application for managing an engineering firm's service and project catalog and tracking contact requests. It uses Spring Boot, Thymeleaf and MySQL. My contributions focused on the demo, project documentation and the planning dashboard.
