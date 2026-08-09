# 🚀 Guía Rápida - Ejecutar desde VS Code

## ⭐ FORMA MÁS FÁCIL

### Paleta de Comandos (Recomendado)
1. Presiona **Ctrl + Shift + P**
2. Escribe: `Ejecutar Tarea`
3. Selecciona: **🚀 Compilar y Ejecutar**

---

## Atajos de Teclado

### Compilar Solo
- **Ctrl + Shift + B** → Compila el proyecto

---

## Métodos Alternativos

### 1️⃣ Terminal Integrado
```
Ctrl + ` (backtick)
```
Luego escribe:
```powershell
$javafxPath = 'C:\javafx\javafx-sdk-21.0.11\lib'; $javafxModules = 'javafx.controls,javafx.graphics,javafx.base,javafx.fxml,javafx.swing'; java --module-path $javafxPath --add-modules $javafxModules --enable-native-access=javafx.graphics -cp 'bin/implementacion' implementacion.juego
```

### 2️⃣ Menú Terminal
1. **Terminal** → **Ejecutar Tarea**
2. Selecciona:
   - 🔨 Compilar Videojuego
   - ▶️ Ejecutar Videojuego
   - 🚀 Compilar y Ejecutar
   - 🧹 Limpiar (Eliminar bin)

---

## Tareas Disponibles

| Tarea | Descripción |
|-------|------------|
| 🔨 **Compilar Videojuego** | Solo compila, sin ejecutar |
| ▶️ **Ejecutar Videojuego** | Ejecuta si ya está compilado |
| 🚀 **Compilar y Ejecutar** | Compila y ejecuta en uno |
| 🧹 **Limpiar** | Elimina la carpeta bin |

---

## Controles del Juego

- **← →** Flechas: Mover jugador
- **ESPACIO**: Disparar
- **↑ ↓** (si está implementado)

---

## ¿Problemas?

Si hay errores de compilación, aparecerán en el panel **PROBLEMAS** de VS Code con líneas clickeables.

**💡 Tip:** Si aparece error de módulos JavaFX, asegúrate de tener JavaFX en:
```
C:\javafx\javafx-sdk-21.0.11
```

¡Disfruta! 🎮
