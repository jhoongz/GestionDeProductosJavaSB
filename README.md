# 🛒 Sistema de Gestión de Productos, Clientes y Órdenes

     Este proyecto consiste en una **API REST** desarrollada utilizando **Java 21** y **Spring Boot 3.5**, diseñada para administrar productos, clientes y órdenes de compra dentro de un sistema de gestión comercial. El objetivo principal fue aplicar conceptos de arquitectura backend moderna, persistencia de datos y buenas prácticas de desarrollo utilizando el ecosistema Spring.

## 📖 Storytelling

     El proyecto comenzó con la implementación de un CRUD básico para productos y clientes, pero rápidamente evolucionó hacia una arquitectura más robusta y escalable basada en capas (`Controller`, `Service`, `Repository`, `Mapper` y `DTOs`). A medida que el sistema crecía, surgió la necesidad de desacoplar las entidades de las respuestas HTTP, lo que llevó a la incorporación de objetos de transferencia de datos y mapeadores dedicados.

     Uno de los desafíos más interesantes fue la implementación del módulo de órdenes, debido a las relaciones entre clientes, productos y los distintos ítems que componen cada compra. Esto implicó trabajar con relaciones `OneToMany` y `ManyToOne` en JPA, así como calcular automáticamente subtotales y totales durante la creación y actualización de pedidos.

     Posteriormente se incorporó un sistema centralizado de manejo de errores mediante excepciones personalizadas y `@RestControllerAdvice`, permitiendo devolver respuestas consistentes y amigables para cualquier consumidor de la API.

     Finalmente se integró **Swagger/OpenAPI** para documentar automáticamente todos los endpoints y facilitar las pruebas del sistema, complementando el desarrollo con una pequeña interfaz web destinada exclusivamente a consumir y validar el funcionamiento de la API.

---

## ✨ Características Principales

### 📦 Gestión de Productos

* Alta de productos.
* Consulta individual y listado completo.
* Actualización total y parcial.
* Eliminación individual y masiva.
* Validaciones sobre los datos recibidos.

### 👥 Gestión de Clientes

* Registro de clientes.
* Consulta individual y listado completo.
* Actualización total y parcial.
* Eliminación individual y masiva.
* Validaciones de email y datos obligatorios.

### 🧾 Gestión de Órdenes

* Creación de órdenes asociadas a clientes.
* Asociación de múltiples productos por orden.
* Cálculo automático de subtotales y total de compra.
* Consulta individual y listado completo.
* Actualización y eliminación de órdenes.

### ⚠️ Manejo Global de Excepciones

* Excepciones personalizadas para recursos inexistentes.
* Respuestas HTTP consistentes.
* Mensajes de error centralizados mediante `@RestControllerAdvice`.

### 📑 Documentación Automática

* Integración completa con Swagger/OpenAPI.
* Visualización y prueba de endpoints desde el navegador.

---

## 🛠️ Tecnologías y Conceptos Utilizados

### Backend

* **Java 21**
* **Spring Boot 3.5**
* **Spring Data JPA**
* **Hibernate**
* **Spring Validation**
* **Lombok**
* **Maven**
* **MySQL**

### Documentación

* **Swagger / OpenAPI**

### Conceptos Aplicados

* Arquitectura por capas.
* Programación Orientada a Objetos.
* DTO Pattern.
* Mapper Pattern.
* Inyección de Dependencias.
* Manejo Global de Excepciones.
* Relaciones JPA (`OneToMany`, `ManyToOne`).
* Validaciones mediante anotaciones.
* API RESTful.

---

## 📂 Estructura del Proyecto

     El proyecto fue organizado siguiendo una arquitectura desacoplada y escalable:

```text
src/main/java
│
├── controller
│
├── service
│
├── repository
│
├── entity
│
├── dto
│   ├── request
│   └── response
│
├── mapper
│
├── exception
│   ├── GlobalExceptionHandler
│   ├── ProductNotFoundException
│   ├── CustomerNotFoundException
│   ├── OrderNotFoundException
│   └── ErrorResponse
│
└── config
```

---

## 🔗 Endpoints Disponibles

### Productos

| Método | Endpoint        |
| ------ | --------------- |
| GET    | `/product`      |
| GET    | `/product/{id}` |
| POST   | `/product`      |
| PUT    | `/product/{id}` |
| PATCH  | `/product/{id}` |
| DELETE | `/product`      |
| DELETE | `/product/{id}` |

### Clientes

| Método | Endpoint         |
| ------ | ---------------- |
| GET    | `/customer`      |
| GET    | `/customer/{id}` |
| POST   | `/customer`      |
| PUT    | `/customer/{id}` |
| PATCH  | `/customer/{id}` |
| DELETE | `/customer`      |
| DELETE | `/customer/{id}` |

### Órdenes

| Método | Endpoint       |
| ------ | -------------- |
| GET    | `/orders`      |
| GET    | `/orders/{id}` |
| POST   | `/orders`      |
| PUT    | `/orders/{id}` |
| PATCH  | `/orders/{id}` |
| DELETE | `/orders`      |
| DELETE | `/orders/{id}` |

---

## 📚 Documentación Swagger

Una vez iniciada la aplicación, la documentación interactiva se encuentra disponible en:

```text
http://localhost:8080/swagger-ui.html
```

o

```text
http://localhost:8080/swagger-ui/index.html
```

También es posible acceder al documento OpenAPI en formato JSON desde:

```text
http://localhost:8080/v3/api-docs
```

---

## 💻 Frontend

     Con el objetivo de facilitar las pruebas y demostrar el funcionamiento del backend, se desarrolló una pequeña interfaz web utilizando **HTML**, **CSS**, **JavaScript** y **Bootstrap**. Esta interfaz consume los endpoints de la API y permite visualizar tanto respuestas exitosas como errores provenientes del sistema de excepciones implementado en el backend.

---

## 👤 Autor

* **Nombre:** Jonathan Antonio Gomez
* **Tecnologías Principales:** Java, Spring Boot y MySQL
* **Proyecto Académico:** API REST desarrollada como práctica integral de Back-End Java.

**Este proyecto fue creado con el objetivo de consolidar conocimientos sobre desarrollo backend moderno utilizando Spring Boot. Si deseas realizar mejoras o sugerencias, no dudes en abrir un Issue o realizar un Pull Request en el repositorio de GitHub.**