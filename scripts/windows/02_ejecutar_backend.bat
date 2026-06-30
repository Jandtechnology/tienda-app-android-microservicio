@echo off
cd /d "%~dp0..\..\backend\tienda-service"
echo ==========================================
echo Ejecutando microservicio tienda-service
echo ==========================================
echo API: http://localhost:8080/api/productos
echo Consola H2: http://localhost:8080/h2-console
echo.
mvn spring-boot:run
pause
