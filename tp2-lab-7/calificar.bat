@echo off
setlocal
set "LIB_DIR=lib"
set "BIN_DIR=bin"
set "SRC_DIR=src"
set "TEST_DIR=test"
set "CP=%BIN_DIR%;%LIB_DIR%\junit-platform-console-standalone.jar"

echo Compilando codigo fuente y pruebas...
if not exist %BIN_DIR% mkdir %BIN_DIR%

javac -d %BIN_DIR% -cp "%CP%" ^
    %SRC_DIR%\ui\config\*.java ^
    %SRC_DIR%\ui\components\*.java ^
    %SRC_DIR%\ui\panels\*.java ^
    %SRC_DIR%\*.java ^
    %TEST_DIR%\*.java

if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Error de compilacion.
    pause
    exit /b %ERRORLEVEL%
)

echo.
java -cp "%CP%" Grader
echo.
pause
