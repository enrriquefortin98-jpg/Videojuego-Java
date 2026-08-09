package implementacion.clases;

import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;


public class Jugador extends ObjetoJuego {
   
    private int vidas;
 
  
    public Jugador(int x, int y, String nombreImagen, int velocidad, int vidas) {
        super(x, y, nombreImagen, velocidad);
        this.vidas = vidas;
    }

    public int getVidas() {
        return vidas;
    }
    public void setVidas(int vidas) {
        this.vidas = vidas;
    }
    

    //se ejecuta por cada iteracion del ciclo de juego 
    @Override
    public void pintar(GraphicsContext graficos){
        graficos.drawImage(juego.imagenes.get(nombreImagen), x, y,100,100);
    }

    @Override
   public void mover(){
    if (x>700)
        x=-80;
        if(juego.arriba){
            y-=velocidad;//mover hacia arriba
        }
        if(juego.abajo){
            y+=velocidad;//mover hacia abajo
        }
        if(juego.izquierda){
            x-=velocidad;
        }
        if(juego.derecha){
            x+=velocidad;//mover hacia derecha
        }
    }

}
