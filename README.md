# Gestión de incidencias

## Ejecución

Requisitos: JDK 17 y Maven.

Para arrancar la aplicación y ejecutar los tests unitarios:

```bash
mvn clean verify spring-boot:run
```

Acceso a la aplicación: http://localhost:8080

La aplicación utiliza H2 en memoria. Los datos de ejemplo se cargan automáticamente al iniciar usando el fichero database.sql.

## Decisiones técnicas

- **Arquitectura por capas:** separación entre Controller, Service y Repository para diferenciar la gestión HTTP, la lógica de negocio y el acceso a datos.
- **Spring Data JPA:** simplifica las operaciones de persistencia y el acceso a la base de datos.
- **H2:** elegida por su facilidad de configuración y porque nos permite que cualquiera pueda probar esta app.
- **Prioridad y EstadoIncidencia:** se decide utilizar un enum, por el tiempo asignado.
- **DTOs y validaciones:** permiten controlar los datos de entrada y salida de la API y evitar exponer directamente las entidades.
- **JUnit 5 y Mockito:** utilizados para probar la lógica del servicio de forma aislada.
- **HTML, CSS y JavaScript nativo:** suficientes para implementar una interfaz sencilla sin añadir dependencias innecesarias ni frameworks para la prueba.

## Mejoras pendientes

Con más tiempo, mejoraría los siguientes aspectos:

- EstadoIncidencia y Prioridad serían dos tablas en BBDD, con sus atributos y sus restricciones con la tabla Incidencias. 
- Ampliar las pruebas unitarias y añadir pruebas de integración de la API.
- Incorporar paginación y ordenación en el listado.
- Añadir autenticación y autorización de usuarios.
- Incorporar una base de datos persistente para un entorno de producción.
- Añadir una API de gestión de usuarios.
- Documentación exahustiva de la aplicación, con su manual de usuario, integraciones, BBDD, etc.

## Uso de inteligencia artificial

Se ha utilizado IA como herramienta de apoyo durante el desarrollo para resolver dudas técnicas, contrastar decisiones de implementación, depurar errores y revisar código.

También se ha utilizado como apoyo en la preparación de pruebas.

Se utiliza por último para la creación de la parte visual de la prueba, al no ser objeto de evaluación en esta prueba, ha permitido ahorrar en tiempo para crearla.