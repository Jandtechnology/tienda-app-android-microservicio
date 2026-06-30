@echo off
echo ==========================================
echo Verificando Java y Maven
echo ==========================================
java -version
if errorlevel 1 (
  echo ERROR: Java no esta instalado o no esta en el PATH.
) else (
  echo Java OK.
)
echo.
mvn -version
if errorlevel 1 (
  echo ERROR: Maven no esta instalado o no esta en el PATH.
) else (
  echo Maven OK.
)
echo.
echo Si ambos aparecen correctamente, puedes ejecutar el backend.
pause
