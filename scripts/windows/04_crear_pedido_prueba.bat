@echo off
echo ==========================================
echo Creando pedido de prueba
echo ==========================================
curl -X POST http://localhost:8080/api/pedidos -H "Content-Type: application/json" -d "{\"nombreCliente\":\"Juan Perez\",\"correoCliente\":\"juan@test.com\",\"telefono\":\"912345678\",\"direccion\":\"Santiago\",\"metodoPago\":\"Transferencia simulada\",\"items\":[{\"productoId\":1,\"cantidad\":1}]}"
echo.
pause
