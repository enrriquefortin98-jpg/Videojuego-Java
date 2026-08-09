# Script para ejecutar el videojuego con JavaFX
$javafxPath = "C:\javafx\javafx-sdk-21.0.11\lib"
$javafxModules = "javafx.controls,javafx.graphics,javafx.base,javafx.fxml,javafx.swing"
$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path

# Compilar
Write-Host "Compilando..." -ForegroundColor Green
$javafxModulesCompile = "javafx.controls,javafx.graphics,javafx.base,javafx.fxml"
javac -d "$projectPath\bin\implementacion" --module-path "$javafxPath" --add-modules $javafxModulesCompile -cp "$projectPath\src" "$projectPath\src\implementacion\juego.java" "$projectPath\src\implementacion\clases\*.java"

if ($LASTEXITCODE -ne 0) {
    Write-Host "Error durante la compilación" -ForegroundColor Red
    exit 1
}

Write-Host "Compilación exitosa" -ForegroundColor Green

# Ejecutar
Write-Host "Ejecutando juego..." -ForegroundColor Green
java --module-path "$javafxPath" --add-modules $javafxModules --enable-native-access=javafx.graphics -cp "$projectPath\bin\implementacion" implementacion.juego
