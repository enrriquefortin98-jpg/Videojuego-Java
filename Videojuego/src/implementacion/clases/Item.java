package implementacion.clases;

import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Item extends ObjetoJuego {
    private int cantidadVidas;
    private boolean capturado=false;

   


    public Item(int x, int y, String nombreImagen, int velocidad, int cantidadVidas) {
        super(x, y, nombreImagen, velocidad);
        this.cantidadVidas = cantidadVidas;
        
        this.ancho=(int)juego.imagenes.get("item1").getWidth();
        this.alto=(int)juego.imagenes.get("item1").getHeight();
    }

 

   @Override
   public void pintar(GraphicsContext graficos) {
        if (this.capturado) {
            return; //no pintar el item si ya fue capturado
        } else {
        graficos.drawImage(juego.imagenes.get("item1"), this.x, this.y );
        }

    }
    
   
    

   @Override
   public void mover() {
 
   }
   public Rectangle obtenerRectangulo (){
        return new Rectangle(x, y, ancho, alto);
}
  public int getCantidadVidas() {
        return cantidadVidas;
    }

    public void setCantidadVidas(int cantidadVidas) {
        this.cantidadVidas = cantidadVidas;
    }

     public boolean isCapturado() {
        return capturado;
    }

    public void setCapturado(boolean capturado) {
        this.capturado = capturado;
    }


}
