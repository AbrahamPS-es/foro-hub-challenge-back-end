# 📚 ForoHub - API REST para Foro de Discusión

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-brightgreen)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6.x-green)
![JWT](https://img.shields.io/badge/JWT-Auth0-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue)

API REST desarrollada con Spring Boot para la gestión de un foro de discusión,
implementando autenticación JWT y operaciones CRUD completas.

</div>

## 📋 Tabla de Contenidos
- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Configuración](#-configuración)
- [Ejecución](#-ejecución)
- [Endpoints](#-endpoints)
- [Autenticación](#-autenticación)

## ✨ Características

### 🔐 Autenticación y Seguridad
- Registro de nuevos usuarios
- Login con generación de token JWT
- Tokens con expiración (2 horas)
- Endpoints protegidos mediante Spring Security
- Contraseñas encriptadas con BCrypt

### 📝 Gestión de Tópicos (CRUD Completo)
- ✅ **POST /topics** - Crear nuevo tópico
- ✅ **GET /topics** - Listar todos (con paginación)
- ✅ **GET /topics/{id}** - Ver detalle de un tópico
- ✅ **PUT /topics/{id}** - Actualizar tópico completo
- ✅ **PATCH /topics/{id}** - Actualización parcial
- ✅ **DELETE /topics/{id}** - Eliminación física
- ✅ **DELETE /topics/{id}/soft** - Eliminación lógica

### 🛡️ Reglas de Negocio
- Todos los campos son obligatorios
- No se permiten tópicos duplicados (mismo título y mensaje)
- Solo usuarios autenticados pueden interactuar
- Relación entre tópicos y autores

## 🛠️ Tecnologías

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| Java | 17 | Lenguaje principal |
| Spring Boot | 3.1.5 | Framework de aplicación |
| Spring Web | 3.1.5 | API REST |
| Spring Data JPA | 3.1.5 | Persistencia |
| Spring Security | 6.x | Autenticación y autorización |
| JWT (Auth0) | 4.4.0 | Tokens de autenticación |
| PostgreSQL | 15 | Base de datos |
| Lombok | 1.18.30 | Reducción de boilerplate |
| Validation | 3.1.5 | Validación de datos |
| Maven | 3.9+ | Gestión de dependencias |

## 📁 Estructura del Proyecto
```
src/main/java/com/alura/forohub/
├── ForoHubApplication.java
│
├── topic/                 # Módulo de Tópicos
│   ├── dto/
│   │   ├── TopicRequestDTO.java
│   │   ├── TopicResponseDTO.java
│   │   └── TopicUpdateDTO.java
│   ├── Course.java
│   ├── Topic.java
│   ├── TopicController.java
│   └── TopicRepository.java
│
├── user/                  # Módulo de Usuarios
│   ├── dto/
│   │   ├── AuthRequestDTO.java
│   │   ├── AuthResponseDTO.java
│   │   ├── UserRequestDTO.java
│   │   └── UserResponseDTO.java
│   ├── UserRole.java
│   ├── User.java
│   ├── UserRepository.java
│   └── AuthenticationController.java
│
└── infra/                 # Infraestructura
    ├── exception/
    │   ├── ErrorResponse.java
    │   ├── DuplicateTopicException.java
    │   └── GlobalExceptionHandler.java
    └── security/
        ├── SecurityConfigurations.java
        ├── SecurityFilter.java
        ├── TokenService.java
        └── AuthenticationService.java

src/main/resources/
└── application.properties
```

## 🔧 Configuración

Edita `src/main/resources/application.properties` con tus credenciales y secretos.

Recomendación: manejar secretos por variables de entorno (ej. `JWT_SECRET`) y no commitear valores reales.

## 🚀 Ejecución

### Requisitos Previos
- Java 17 o superior
- PostgreSQL 15 o superior
- Maven 3.9 o superior
- Postman o similar para pruebas

### Pasos para Ejecutar
**1. Clona el repositorio:**
```bash
git clone https://github.com/AbrahamPS-es/foro-hub-challenge-back-end.git
cd foro-hub-challenge-back-end
```

**2. Configura la base de datos PostgreSQL:**
- Crea una base de datos llamada `forohub`
```sql
CREATE DATABASE forohub;
```

**3. Configura la aplicación:**
- Edita `src/main/resources/application.properties` con tus credenciales de PostgreSQL y una clave secreta para JWT.

**4. Compila y ejecuta la aplicación:**
```bash
mvn clean install
mvn spring-boot:run
```

**5. La API estará disponible en:**
- `http://localhost:8080`

## 📌 Endpoints

### Autenticación
- `POST /auth/register` — Registro de usuario
- `POST /auth/login` — Login y obtención de token JWT

### Tópicos
- `GET /topics` — Listar tópicos (paginado)
- `GET /topics/{id}` — Obtener tópico por id
- `POST /topics` — Crear tópico
- `PUT /topics/{id}` — Actualizar tópico
- `PATCH /topics/{id}` — Actualizar parcialmente
- `DELETE /topics/{id}` — Eliminar físicamente
- `DELETE /topics/{id}/soft` — Eliminación lógica

## 🔐 Autenticación

Para consumir endpoints protegidos, envía el token JWT en el header:

`Authorization: Bearer <token>`

## 🧪 Ejemplos de uso

### Registrar usuario
**POST** `http://localhost:8080/auth/register`

Body:
```json
{
  "username": "ejemplo",
  "email": "ejemplo@email.com",
  "password": "123456"
}
```

Respuesta (ejemplo):
```json
{
  "id": 1,
  "username": "ejemplo",
  "email": "ejemplo@email.com",
  "createdAt": "2026-02-22T05:38:06.0965282",
  "role": "USER"
}
```

### Login (obtener token)
**POST** `http://localhost:8080/auth/login`

Body:
```json
{
  "username": "ejemplo",
  "password": "123456"
}
```

Respuesta (ejemplo):
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "userId": 1,
  "username": "ejemplo",
  "role": "USER"
}
```

### Consumir un endpoint protegido
Ejemplo usando el token devuelto por `/auth/login`.

**GET** `http://localhost:8080/topics`

Header:
- `Authorization: Bearer <token>`