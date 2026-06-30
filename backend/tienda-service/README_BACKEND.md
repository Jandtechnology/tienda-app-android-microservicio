# Backend - tienda-service

Microservicio REST con Spring Boot para productos y pedidos.

## Ejecutar

```bash
mvn spring-boot:run
```

## API

```text
GET    /api/productos
GET    /api/productos/{id}
POST   /api/productos
PUT    /api/productos/{id}
DELETE /api/productos/{id}

POST   /api/pedidos
GET    /api/pedidos
GET    /api/pedidos/{id}
```

## Base de datos

H2 en memoria:

```text
http://localhost:8080/h2-console
jdbc:h2:mem:tiendadb
user: sa
password: vacío
```
