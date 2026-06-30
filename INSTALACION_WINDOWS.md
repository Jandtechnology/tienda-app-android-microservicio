# Instalación y prueba en Windows 11

Esta guía sirve para probar el proyecto **Tienda App Android + Microservicio**.

## 1. Instalar herramientas necesarias

Necesitas:

- Android Studio.
- JDK 17 o superior.
- Apache Maven.
- Opcional: Postman o Thunder Client. También puedes usar `curl` desde PowerShell.

## 2. Verificar instalación

Abre PowerShell y ejecuta:

```powershell
java -version
mvn -version
```

Debe aparecer Java 17 o superior y una versión de Maven.

## 3. Ejecutar backend

Desde PowerShell:

```powershell
cd RUTA_DONDE_DESCOMPRIMISTE\TiendaAppAndroidMicroservicio\backend\tienda-service
mvn spring-boot:run
```

La API debe quedar en:

```text
http://localhost:8080
```

## 4. Probar API desde navegador

Abre:

```text
http://localhost:8080/api/productos
```

Si ves productos en JSON, el backend está correcto.

## 5. Probar API desde PowerShell

```powershell
curl http://localhost:8080/api/productos
```

Crear pedido de prueba:

```powershell
curl -X POST http://localhost:8080/api/pedidos `
  -H "Content-Type: application/json" `
  -d '{"nombreCliente":"Juan Perez","correoCliente":"juan@test.com","telefono":"912345678","direccion":"Santiago","metodoPago":"Transferencia simulada","items":[{"productoId":1,"cantidad":1}]}'
```

## 6. Abrir app Android

En Android Studio:

1. Selecciona **Open**.
2. Abre esta carpeta:

```text
TiendaAppAndroidMicroservicio\android-app\TiendaAppCompose
```

3. Espera la sincronización de Gradle.
4. Crea un emulador desde **Device Manager**.
5. Ejecuta la app.

## 7. Importante para emulador

La app usa esta URL:

```kotlin
http://10.0.2.2:8080/
```

`10.0.2.2` permite que el emulador Android se conecte al `localhost` de tu computador.

## 8. Si usas teléfono físico

Cambia en:

```text
android-app\TiendaAppCompose\app\src\main\java\cl\duoc\tiendaapp\data\network\RetrofitClient.kt
```

Esta línea:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/"
```

Por la IP local de tu PC:

```kotlin
private const val BASE_URL = "http://192.168.1.50:8080/"
```

Además, el celular y el computador deben estar en la misma red Wi-Fi.

## 9. Orden correcto de prueba

1. Ejecutar backend.
2. Probar `http://localhost:8080/api/productos`.
3. Abrir Android Studio.
4. Ejecutar emulador.
5. Ejecutar app.
6. Ver catálogo.
7. Agregar producto al carrito.
8. Completar formulario.
9. Enviar pedido.

## 10. Errores comunes

### Error: `mvn no se reconoce`

Maven no está instalado o no está en el PATH.

### Error: `JAVA_HOME no está definido`

Debes configurar `JAVA_HOME` apuntando al JDK.

### Android no carga productos

Revisa:

- Backend encendido.
- Puerto 8080 libre.
- URL `10.0.2.2` si es emulador.
- Firewall de Windows si usas teléfono físico.

### Error de Gradle

En Android Studio usa:

```text
File > Sync Project with Gradle Files
```

Si persiste, revisa la versión de Android Studio y SDK instalado.
