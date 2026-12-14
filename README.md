# Control de Tareas

Aplicación web Full Stack para organizar y administrar tareas personales. El proyecto separa el frontend del backend y utiliza una API REST para intercambiar información.

> Estado: en planificación / desarrollo inicial.

## Stack tecnológico

### Frontend
- **React** — construcción de interfaces mediante componentes.
- **TypeScript** — tipado estático.
- **Vite** — entorno de desarrollo y build.
- **HTML y JSX** — estructura de las vistas.
- **CSS y Tailwind CSS** — estilos y diseño responsive.
- **React Router** — navegación.

### Backend
- **Java 21 LTS** — lenguaje del backend.
- **Spring Boot** — framework principal.
- **Spring Web** — API REST.
- **Spring Security** — autenticación y autorización.
- **Spring Data JPA + Hibernate** — persistencia.
- **Maven** — dependencias y construcción.

### Base de datos
- **PostgreSQL** — base de datos relacional.
- **Flyway** — migraciones y versionado del esquema.

### Herramientas
- IntelliJ IDEA
- Visual Studio Code
- Pgadmin
- Postman
- Git y GitHub
- Docker

## Arquitectura

El sistema utiliza una arquitectura cliente-servidor:

```text
React + TypeScript
       |
       | HTTP / JSON (API REST)
       v
Java + Spring Boot
       |
       | Spring Data JPA / Hibernate
       v
   PostgreSQL
```

El frontend no accede directamente a la base de datos. Las solicitudes pasan por el backend, donde se aplican validaciones, reglas de negocio y controles de seguridad.

## Funcionalidades previstas

- Registro e inicio de sesión.
- Panel principal con resumen de tareas.
- Crear, consultar, editar y eliminar tareas.
- Categorías personalizadas por usuario.
- Prioridades personalizadas por usuario.
- Estados: pendiente, en progreso y completada.
- Búsqueda, filtros y ordenamiento.
- Perfil y configuración del usuario.

## Estructura del repositorio

```text
control-de-tareas/
├── frontend/
│   └── src/
│       ├── components/
│       ├── pages/
│       ├── services/
│       ├── hooks/
│       ├── contexts/
│       ├── types/
│       └── assets/
├── backend/
│   └── src/main/java/com/controltareas/
│       ├── config/
│       ├── controller/
│       ├── dto/
│       ├── model/
│       ├── repository/
│       ├── security/
│       └── service/
├── README.md
└── .gitignore
```

La estructura es inicial y podrá modificarse según las necesidades del proyecto.

## Seguridad

- Spring Security protegerá los endpoints.
- Se evaluará JWT para la autenticación entre frontend y backend.
- Las contraseñas se almacenarán mediante hashing seguro, nunca en texto plano.
- Cada usuario solo podrá consultar y modificar sus propios recursos.
- Las credenciales y secretos se configurarán mediante variables de entorno y no se subirán al repositorio.
