# 🎮 VIDEOJUEGO - Instrucciones de Compilación y Ejecución

## Requisitos Previos
- **Java 21+** instalado
- **JavaFX SDK 21.0.11** descargado en `C:\javafx\javafx-sdk-21.0.11`

Si tienes JavaFX en otra ruta, edita el script correspondiente y cambia la ruta.

## Opción 1: Ejecutar desde Command Prompt (Recomendado)
```batch
cd "c:\Users\user17\Desktop\video juego\Videojuego\videojuego"
run.bat
```

## Opción 2: Ejecutar desde PowerShell
```powershell
cd "c:\Users\user17\Desktop\video juego\Videojuego\videojuego"
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
.\run.ps1
```

## Opción 3: Comando Manual (PowerShell)
```powershell
$javafxPath = "C:\javafx\javafx-sdk-21.0.11\lib"
$javafxModules = "javafx.controls,javafx.graphics,javafx.base,javafx.fxml,javafx.swing"
java --module-path $javafxPath --add-modules $javafxModules --enable-native-access=javafx.graphics -cp "bin/implementacion" implementacion.juego
```

## Controles del Juego
- **Flechas Izquierda/Derecha**: Mover al jugador
- **Espacio**: Disparar proyectil
- **Arriba/Abajo**: Movimiento vertical (si está implementado)

## Archivos Generados
- `bin/implementacion/`: Contiene los archivos .class compilados
- `run.bat`: Script para Windows Command Prompt
- `run.ps1`: Script para Windows PowerShell

---

**¡Disfruta del juego!** 🎯🕹️
