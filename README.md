# Proyecto Biblioteca - Prueba Técnica

Este proyecto es una aplicación de gestión de biblioteca desarrollada como prueba técnica. Contiene el backend en Java Spring Boot y el frontend en Angular, organizados dentro del mismo repositorio para que fuera mas facil entregarlo pero separados en sus respectivos subdirectorios.

---

## Tecnologías utilizadas

- **Backend:**
    - Java 21
    - Spring Boot 3.5.6
    - JJWT (Java JSON Web Token) versión 0.12.7
    - PostgreSQL como base de datos
- **Frontend:**
    - Angular 18
- **Base de datos:** PostgreSQL

---

## Archivos de configuración

> **Importante:** Se está incluyendo el archivo `application-secrets.properties` en el repositorio **solo para fines de pruebas**.

Normalmente, este archivo se debe ignorar en el .gitignore o en el control de versiones que se utilice, ya que contiene información sensible como contraseñas de la base de datos y claves secretas. solo lo dejé para que se pudiera probar el proyecto más facilmente

---

## Usuarios de prueba

Para facilitar las pruebas dejé dos usuarios predefinidos:

| Rol           | Usuario  | Contraseña   |
|---------------|----------|-------------|
| Administrador | admin    | admin123    |
| Empleado      | empleado | empleado123 |

> Estos usuarios permiten probar las funcionalidades según los roles definidos en la aplicación. el administrador puede ver el listado de libros y de categorias asi como gestionarlos, el empleado solo puede ver y gestionar (CRUD) los libros


