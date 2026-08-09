package implementacion.clases;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Proyectil {
    double x, y;
    double velocidadX, velocidadY;
    Image imagen;
    boolean activo = true;

    public Proyectil(double x, double y, double velocidadX, double velocidadY, Image imagen) {
        this.x = x;
        this.y = y;
        this.velocidadX = velocidadX;
        this.velocidadY = velocidadY;
        this.imagen = imagen;
    }

    public void update() {
        x += velocidadX;
        y += velocidadY;
        // Desactivar si sale de pantalla
        if (x < 0 || x > 700 || y < 0 || y > 500) {
            activo = false;
        }
    }

    public void render(GraphicsContext gc) {
        if (activo) {
            gc.drawImage(imagen, x, y, 20, 20);
        }
    }

    public boolean isActivo() {
        return activo;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}