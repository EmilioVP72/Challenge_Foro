# ForoHub API

Una API REST desarrollada en Java utilizando **Spring Boot**. 

### 🚀 Funcionalidades

* **Gestión de Tópicos:** Crear, listar, actualizar y borrar discusiones.
* **Seguridad:** Autenticación con **Spring Security** y tokens **JWT**.
* **Base de Datos:** Uso de **MySQL** para almacenamiento e historial mediante **Flyway**.

### 🛠️ Tecnologías

* Java 25
* Spring Boot
* Spring Data JPA
* Spring Security
* MySQL

### 🔐 Autenticación

Para usar la API:

1. Realiza una petición `POST` al endpoint `/auth/login` con tu `email` y `password` en formato JSON.
2. Recibirás un token JWT en la respuesta.
3. En tus próximas peticiones, incluye el encabezado: `Authorization: Bearer <tu_token>`

### 📌 Endpoints

| Método | URL | Descripción |
| :--- | :--- | :--- |
| `POST` | `/auth/login` | Login de usuario |
| `GET` | `/topics` | Listar todos los tópicos |
| `POST` | `/topics` | Crear un tópico |
| `GET` | `/topics/{id}`| Ver un tópico |
| `PUT` | `/topics/{id}`| Modificar un tópico |
| `DELETE` | `/topics/{id}`| Borrar un tópico |

## 📦 Cómo Ejecutar

### Opción 1: Docker (Recomendada)

Ejecuta el siguiente comando para levantar la app y la base de datos:

```bash
docker-compose up --build
```

### Opción 2: Localmente

Asegúrate de tener MySQL configurado y ejecuta:

```bash
mvn package
java -jar target/forohub-0.0.1-SNAPSHOT.jar
```

Podrás acceder a la documentación interactiva en: http://localhost:8080/swagger-ui.html