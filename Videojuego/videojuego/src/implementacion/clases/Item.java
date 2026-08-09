package implementacion.clases;

import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Item extends ObjetoJuego {
    private int cantidadVidas;
    private boolean capturado=false;
    private static final double SCALE = 0.10; // factor de escala para dibujo del item

   


    public Item(int x, int y, String nombreImagen, int velocidad, int cantidadVidas) {
        super(x, y, nombreImagen, velocidad);
        this.cantidadVidas = cantidadVidas;
        
        this.ancho=(int)juego.imagenes.get("item").getWidth();
        this.alto=(int)juego.imagenes.get("item").getHeight();
    }

 

   @Override
   public void pintar(GraphicsContext graficos) {
        if (this.capturado) {
            return; //no pintar el item si ya fue capturado
        } else {
        javafx.scene.image.Image img = juego.imagenes.get("item");
        if (img == null) return;
        double drawW = this.ancho * SCALE;
        double drawH = this.alto * SCALE;
        graficos.drawImage(img, this.x, this.y, drawW, drawH);
        }

    }
    
   
    

   @Override
   public void mover() {
 
   }
   public Rectangle obtenerRectangulo (){
    double rectW = ancho * SCALE;
    double rectH = alto * SCALE;
    return new Rectangle(x, y, (int)rectW, (int)rectH);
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
