# Employee Management API - Práctica Invex

Microservicio RESTful desarrollado en **Java 17** y **Spring Boot** bajo **Arquitectura Hexagonal (Puertos y Adaptadores)** para la gestión integral de empleados (CRUD, búsqueda parcial por nombre y paginación).

---

## Arquitectura y Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework:** Spring Boot (Web, Data JPA, Validation, Actuator)
* **Base de Datos:** MySQL 8
* **Mapeo de Objetos:** MapStruct + Lombok
* **Documentación API:** OpenAPI 3 / Swagger UI
* **Pruebas y Calidad:** JUnit 5, Mockito, JaCoCo, SonarQube
* **Contenerización y CI/CD:** Docker, Docker Compose, GitHub Actions

### Estructura del Proyecto (Hexagonal)
```text
com.invex.practica
├── domain                  # Modelo puro (Employee, PageResult) y excepciones de negocio
├── application             # Puertos de entrada/salida (UseCases) y servicios de aplicación
└── infrastructure          # Adaptadores REST (Controladores, DTOs, Filtros, Swagger), Persistencia JPA y Config
```

---

## Requisitos Previos

* **JDK 17** instalado
* **Maven 3.8+** instalado
* **MySQL 8** en ejecución (o **Docker / Docker Compose**)

---

## Instalación y Ejecución

### Opción 1: Ejecución Local con Maven
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/ayuso8824/invex
   cd PracticaInvex
   ```
2. Configurar las credenciales de MySQL en `src/main/resources/application.properties` o mediante variables de entorno:
   ```bash
   export DB_HOST=localhost
   export DB_PORT=3306
   export DB_NAME=ejemplo
   export DB_USER=root
   export DB_PASSWORD=secret
   ```
3. Compilar y ejecutar:
   ```bash
   mvn clean package -DskipTests
   java -jar target/PracticaInvex-0.0.1-SNAPSHOT.jar
   ```

### Opción 2: Ejecución con Docker Compose
1. Generar el ejecutable `.jar`:
   ```bash
   mvn clean package -DskipTests
   ```
2. Construir y levantar el contenedor:
   ```bash
   docker compose up -d --build
   ```
   *(La API quedará disponible en `http://localhost:8081`).*

---

## Documentación y Monitoreo

* **Swagger UI (Contrato Interactivo):** `http://localhost:8080/swagger-ui/index.html`
* **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`
* **Health Check (Actuator):** `http://localhost:8080/actuator/health`
* **Colección de Postman:** Disponible en la carpeta `/docs/PracticaInvex.postman_collection.json`

### Endpoints Principales

| Método | Ruta | Descripción | Código Éxito |
| :--- | :--- | :--- | :---: |
| `GET` | `/employees` | Lista todos los empleados | `200 OK` |
| `GET` | `/employees/pagination?page=0&size=10` | Lista empleados paginados | `200 OK` |
| `GET` | `/employees/{id}` | Obtiene el detalle de un empleado por ID | `200 OK` / `404` |
| `GET` | `/employees/search?name={name}` | Búsqueda parcial por nombre | `200 OK` |
| `POST` | `/employees` | Registra uno o varios empleados en lote | `201 Created` |
| `POST` | `/employees/employee` | Registra un empleado individual | `201 Created` |
| `PUT` | `/employees/{id}` | Actualiza todos o algunos campos | `200 OK` / `404` |
| `DELETE` | `/employees/{id}` | Elimina un empleado por ID | `204 No Content` |

---

## Ejecución de Pruebas Unitarias y Cobertura

Para ejecutar las pruebas unitarias con JUnit 5 y Mockito junto con el reporte de cobertura JaCoCo:
```bash
mvn clean test jacoco:report
```
El reporte HTML de cobertura se genera en: `target/site/jacoco/index.html`.
    