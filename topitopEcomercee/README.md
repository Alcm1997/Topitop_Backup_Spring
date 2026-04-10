# Topitop Ecommerce API

## Descripción
Este proyecto sirve como el backend para la aplicación de comercio electrónico Topitop. Proporciona un conjunto de servicios RESTful diseñados para gestionar productos, categorías, carrito de compras y datos de usuarios de manera eficiente. La autenticación y gestión de usuarios se integra con Firebase (Google y Facebook).

## Tecnologías Utilizadas
La aplicación está construida utilizando las siguientes tecnologías:

*   **Java 21**: Lenguaje de programación principal.
*   **Spring Boot**: Framework para el desarrollo de la aplicación.
*   **Spring Data JPA**: Para la persistencia de datos y Mapeo Objeto-Relacional (ORM).
*   **PostgreSQL**: Sistema de gestión de bases de datos relacional.
*   **Firebase**: Plataforma utilizada para la autenticación de usuarios (Google y Facebook).
*   **Lombok**: Librería para reducir el código repetitivo.
*   **SpringDoc OpenAPI**: Para la documentación automatizada de la API.
*   **Maven**: Herramienta de construcción y gestión de dependencias.

## Prerrequisitos
Asegúrese de tener instalado el siguiente software antes de configurar el proyecto:

*   Java JDK 21
*   Maven
*   PostgreSQL

## Instalación y Configuración

### 1. Clonar el Repositorio
```bash
git clone https://github.com/JosiasEnriquezQ19/topitopEcomercee.git
cd topitopEcomercee
```

### 2. Configuración de la Base de Datos
Asegúrese de que una instancia de base de datos PostgreSQL esté en ejecución. Configure las credenciales de conexión a la base de datos en el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nombre_de_tu_base_de_datos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
```

### 3. Construir el Proyecto
Ejecute el siguiente comando para construir el proyecto y descargar las dependencias:

```bash
mvn clean install
```

## Ejecución
Para ejecutar la aplicación localmente, utilice el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación estará accesible en `http://localhost:8080`.

## Documentación de la API
Una vez que la aplicación esté en ejecución, la documentación interactiva de la API (Swagger UI) se puede acceder en:

*   `http://localhost:8080/swagger-ui.html`
*   `http://localhost:8080/v3/api-docs`

## Contribución
Para contribuir a este proyecto, por favor siga estos pasos:

1.  Haga un Fork del repositorio.
2.  Cree una nueva rama para su funcionalidad (`git checkout -b feature/nueva-funcionalidad`).
3.  Haga Commit de sus cambios (`git commit -m 'Agregar nueva funcionalidad'`).
4.  Haga Push a la rama (`git push origin feature/nueva-funcionalidad`).
5.  Abra un Pull Request.

## Licencia
Este proyecto se distribuye bajo la Licencia MIT. Consulte el archivo LICENSE para más información.
