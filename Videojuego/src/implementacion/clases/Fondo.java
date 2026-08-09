package implementacion.clases;

import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;

public class Fondo extends ObjetoJuego {
private String nombreImagen2;
private double x2;

    public Fondo(int x, int y, String nombreImagen,String nombreimagen2, int velocidad) {
        super(x, y, nombreImagen, velocidad);
        this.nombreImagen2 = nombreimagen2;
        this.ancho=(int) juego.imagenes.get("Background").getWidth();
        this.alto=(int) juego.imagenes.get("Background").getHeight();
        this.x2=this.x+this.ancho;
    }

@Override
public void pintar(GraphicsContext graficos) {
    graficos.drawImage(juego.imagenes.get(this.nombreImagen), this.x, this.y);
    graficos.drawImage(juego.imagenes.get(this.nombreImagen2), this.x2, this.y );
}

  @Override
public void mover() {

    if (juego.derecha){
        x -= velocidad;
        x2 -= velocidad;
    }

    if (juego.izquierda){
        x += velocidad;
        x2 += velocidad;
    }

    if (x <= -ancho){
        x = x2 + ancho;
    }

    if (x2 <= -ancho){
        x2 = x + ancho;
    }

    if (x >= ancho){
        x = x2 - ancho;
    }

    if (x2 >= ancho){
        x2 = x - ancho;
    }
}
   
     

}
