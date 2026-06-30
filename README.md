# Tienda App Android + Microservicio

Proyecto base didáctico para una **tienda mínima en Android** con:

- 4 vistas en Android con **Kotlin + Jetpack Compose**.
- 1 formulario de compra.
- Consumo de API con **Retrofit**.
- Microservicio REST con **Spring Boot**.
- Base de datos en memoria **H2** para pruebas rápidas.

> Objetivo: tener una plantilla clara, simple y evaluable para una asignatura donde se exige app Android, API y microservicio.

---

## Arquitectura general

```text
App Android
Kotlin + Jetpack Compose
        ↓ HTTP / JSON
Retrofit
        ↓
Microservicio Spring Boot
        ↓
Base de datos H2
```

---

## Requisitos mínimos cubiertos

| Requisito | Estado | Dónde se cumple |
|---|---:|---|
| 4 vistas | ✅ | Catálogo, Detalle, Carrito, Formulario |
| Formulario | ✅ | FormularioCompraScreen.kt |
| Uso de API | ✅ | TiendaApi.kt con Retrofit |
| Microservicio | ✅ | backend/tienda-service |
| Productos desde API | ✅ | GET /api/productos |
| Registro de pedido | ✅ | POST /api/pedidos |
| Base de datos | ✅ | H2 en memoria |
| Pago real | ❌ | Solo pago simulado, correcto para alcance mínimo |

---

## Estructura del proyecto

```text
TiendaAppAndroidMicroservicio/
├── android-app/
│   └── TiendaAppCompose/
│       └── app/src/main/java/cl/duoc/tiendaapp/
│           ├── data/
│           ├── navigation/
│           ├── ui/screens/
│           ├── ui/theme/
│           ├── viewmodel/
│           └── MainActivity.kt
│
├── backend/
│   └── tienda-service/
│       └── src/main/java/cl/duoc/tienda/
│           ├── controller/
│           ├── dto/
│           ├── model/
│           ├── repository/
│           ├── service/
│           └── TiendaServiceApplication.java
│
└── docs/
    ├── api.http
    └── rubrica_minima.md
```

---

# 1. Ejecutar el microservicio

## Requisitos

- Java 17 o superior.
- Maven instalado.

Entrar a la carpeta:

```bash
cd backend/tienda-service
```

Ejecutar:

```bash
mvn spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080
```

---

## Probar productos

Abrir en el navegador o Postman:

```text
GET http://localhost:8080/api/productos
```

También puedes usar el archivo:

```text
docs/api.http
```

---

## Consola H2

```text
http://localhost:8080/h2-console
```

Datos de conexión:

```text
JDBC URL: jdbc:h2:mem:tiendadb
User: sa
Password: 
```

---

# 2. Ejecutar la app Android

## Requisitos

- Android Studio.
- SDK Android instalado.
- Emulador Android o teléfono físico.

Abrir esta carpeta en Android Studio:

```text
android-app/TiendaAppCompose
```

Luego:

1. Esperar que Gradle sincronice.
2. Ejecutar el microservicio primero.
3. Correr la app en un emulador.

---

## Importante sobre la URL de la API

En emulador Android se usa:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/"
```

Ese valor está en:

```text
android-app/TiendaAppCompose/app/src/main/java/cl/duoc/tiendaapp/data/network/RetrofitClient.kt
```

Si usas teléfono físico, cambia `10.0.2.2` por la IP local de tu computador, por ejemplo:

```kotlin
private const val BASE_URL = "http://192.168.1.50:8080/"
```

El teléfono y el computador deben estar en la misma red Wi-Fi.

---

# 3. Flujo funcional de la app

```text
Catálogo de productos
        ↓
Detalle del producto
        ↓
Agregar al carrito
        ↓
Carrito de compras
        ↓
Formulario de compra
        ↓
Pedido registrado en el microservicio
```

---

# 4. Endpoints principales

## Productos

```text
GET    /api/productos
GET    /api/productos/{id}
POST   /api/productos
PUT    /api/productos/{id}
DELETE /api/productos/{id}
```

## Pedidos

```text
POST   /api/pedidos
GET    /api/pedidos
GET    /api/pedidos/{id}
```

---

# 5. Endpoints usados por Android

La app Android usa principalmente:

```text
GET  /api/productos
GET  /api/productos/{id}
POST /api/pedidos
```

---

# 6. Qué mejorar después

Cuando el proyecto mínimo ya funcione, se puede mejorar con:

- Login de usuario.
- JWT.
- Imágenes reales en servidor.
- Persistencia con MySQL o PostgreSQL.
- Docker.
- Swagger/OpenAPI.
- Tests unitarios.
- Separación en varios microservicios.

No recomiendo partir por eso si la exigencia mínima es solo app + formulario + API + microservicio.

---

# 7. Nota honesta

Este proyecto fue generado como plantilla base. En este entorno no se ejecutó Android Studio ni Gradle con SDK Android, por lo tanto se debe abrir y sincronizar en Android Studio para validar dependencias locales. El backend está preparado para ejecutarse con Maven.
