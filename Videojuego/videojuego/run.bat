@echo off
REM Script para ejecutar el videojuego con JavaFX
setlocal enabledelayedexpansion

set JAVAFX_PATH=C:\javafx\javafx-sdk-21.0.11\lib
set JAVAFX_MODULES=javafx.controls,javafx.graphics,javafx.base,javafx.fxml,javafx.swing
set PROJECT_PATH=%~dp0

echo.
echo Compilando...
javac -d "%PROJECT_PATH%bin\implementacion" --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.graphics,javafx.base,javafx.fxml -cp "%PROJECT_PATH%src" "%PROJECT_PATH%src\implementacion\juego.java" "%PROJECT_PATH%src\implementacion\clases\*.java"

if errorlevel 1 (
    echo Error durante la compilacion
    pause
    exit /b 1
)

echo Compilacion exitosa
echo.
echo Ejecutando juego...
java --module-path "%JAVAFX_PATH%" --add-modules %JAVAFX_MODULES% --enable-native-access=javafx.graphics -cp "%PROJECT_PATH%bin\implementacion" implementacion.juego

pause
