package implementacion.clases;

import javafx.scene.canvas.GraphicsContext;

public abstract class ObjetoJuego {
    protected double x;
    protected double y;
    protected String nombreImagen;
    protected int velocidad;
    protected int ancho;
    protected int alto;

    
    public ObjetoJuego(int x, int y, String nombreImagen, int velocidad) {
        this.x = x;
        this.y = y;
        this.nombreImagen = nombreImagen;
        this.velocidad = velocidad;
    }
    
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public String getNombreImagen() {
        return nombreImagen;
    }

    public void setNombreImagen(String nombreImagen) {
        this.nombreImagen = nombreImagen;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public abstract void pintar(GraphicsContext graficos);
   
    public abstract void mover();

}
