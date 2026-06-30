# Android - TiendaAppCompose

App Android mínima con Kotlin + Jetpack Compose.

## Vistas

1. `CatalogoScreen`: lista productos desde la API.
2. `DetalleProductoScreen`: muestra detalle de producto.
3. `CarritoScreen`: administra productos agregados.
4. `FormularioCompraScreen`: registra pedido en el microservicio.

## Archivo clave para cambiar URL API

```text
app/src/main/java/cl/duoc/tiendaapp/data/network/RetrofitClient.kt
```

Emulador:

```kotlin
http://10.0.2.2:8080/
```

Teléfono físico:

```kotlin
http://IP_DEL_PC:8080/
```
