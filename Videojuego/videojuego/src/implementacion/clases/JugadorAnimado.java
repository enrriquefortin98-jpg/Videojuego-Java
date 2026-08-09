package implementacion.clases;

import java.util.HashMap;
import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;


public class JugadorAnimado extends ObjetoJuego {
   
    private int vidas;
    private HashMap<String, Animacion> animaciones; 
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;
    private String animacionActual;
    // private double velocidadY = 0;
    // private boolean enSuelo = true;
    // private double gravedad = 0.8;
    // private double impulsoSalto = -15;
    // private int sueloY = 304; // ajusta a tu piso
    private int direccion=1; //1 para derecha, -1 para izquierda
    private boolean agachado = false;
    public boolean golpeoObstaculo = false;
 
  
   

    public int getDireccion() {
        return direccion;
    }

    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }

 

    public JugadorAnimado(int x, int y, String nombreImagen, int velocidad, int vidas, String animacionActual) {
        super(x, y, nombreImagen, velocidad);
        this.vidas = vidas;
        this.animacionActual = animacionActual;
        this.animaciones = new HashMap<String, Animacion>();
        inicializarAnimaciones();
    }

    public int getVidas() {
        return vidas;
    }
    public void setVidas(int vidas) {
        this.vidas = vidas;
    }


    public void inicializarAnimaciones() {
        //aqui se inicializan las animaciones del jugador
        Rectangle coordenadasCorrer[] = {
            new Rectangle(30, 321, 130, 131),
            new Rectangle(170, 322, 120, 129),
        };
        Animacion animacionCorrer = new Animacion(0.1, juego.imagenes.get("hombre"), coordenadasCorrer);
        animaciones.put("correr", animacionCorrer);

        Rectangle coordenadasDescanso[] = {
            new Rectangle(435, 603, 130, 134),
        };
        Animacion animacionDescanso = new Animacion(0.05, juego.imagenes.get("hombre"), coordenadasDescanso);
        animaciones.put("descanso", animacionDescanso);

        Rectangle coordenadasSaltar[] = {
            new Rectangle(436, 602, 129, 64),
        };
        Animacion animacionSalto = new Animacion(0.1, juego.imagenes.get("hombre"), coordenadasSaltar);
        animaciones.put("salto", animacionSalto);

        Rectangle coordenadasAgachar[] = {
            new Rectangle(0, 192, 64, 64), 
        };
        Animacion animacionAgachar = new Animacion(0.1, juego.imagenes.get("hombre"), coordenadasAgachar);
        animaciones.put("agachar", animacionAgachar);


    }

    public void saltar() {
        // No hay salto en vista desde arriba
    }
       
    


    public void calcularFrame   (double t){
    if (animacionActual == null) return;
    Animacion anim = animaciones.get(animacionActual);
    if (anim == null) return;
    Rectangle coordenadas = anim.calcularFrameActual(t);
    if (coordenadas == null) return;
    this.xImagen = (int) coordenadas.getX();
    this.yImagen = (int) coordenadas.getY(); 
    this.altoImagen = (int) coordenadas.getHeight();
    this.anchoImagen = (int) coordenadas.getWidth();
    
    }

    public int getAnchoImagen() {
        return anchoImagen;
    }

    public int getAltoImagen() {
        return altoImagen;
    }

    public Rectangle obtenerRectangulo (){
        return new Rectangle(x, y, anchoImagen/2, altoImagen/2);
    }


    //se ejecuta por cada iteracion del ciclo de juego 
@Override
public void pintar(GraphicsContext graficos){
    int escala = 2;
    int anchoDibujo = (anchoImagen > 0) ? anchoImagen / escala : 32;
    int altoDibujo = (altoImagen > 0) ? altoImagen / escala : 32;

    Animacion anim = animaciones.get(animacionActual);
    if (anim == null) return;

    // Usar las coordenadas ya calculadas en calcularFrame(t)
    if (direccion == 1) {
        graficos.drawImage(
            anim.getImagen(),
            xImagen, yImagen,
            anchoImagen, altoImagen,
            x, y,
            anchoDibujo, altoDibujo
        );
    } else {
        graficos.drawImage(
            anim.getImagen(),
            xImagen, yImagen,
            anchoImagen, altoImagen,
            x + anchoDibujo, y,
            -anchoDibujo, altoDibujo
        );
    }
}


  @Override
public void mover() {
    double nuevoX = x;
    double nuevoY = y;

    if (juego.izquierda) nuevoX -= velocidad;
    if (juego.derecha) nuevoX += velocidad;
    if (juego.arriba) nuevoY -= velocidad;
    if (juego.abajo) nuevoY += velocidad;

    // Verificar colision con obstaculos
    golpeoObstaculo = false;
    if (!juego.esObstaculo(nuevoX, nuevoY) && !juego.esObstaculo(nuevoX + anchoImagen/2, nuevoY) &&
        !juego.esObstaculo(nuevoX, nuevoY + altoImagen/2) && !juego.esObstaculo(nuevoX + anchoImagen/2, nuevoY + altoImagen/2)) {
        x = nuevoX;
        y = nuevoY;
    } else if (juego.izquierda || juego.derecha || juego.arriba || juego.abajo) {
        golpeoObstaculo = true;
    }

    // animaciones
    if (juego.izquierda || juego.derecha || juego.arriba || juego.abajo) {
        animacionActual = "correr";
    } else {
        animacionActual = "descanso";
    }
}



       public String getAnimacionActual() {
        return animacionActual;
    }

    public void setAnimacionActual(String animacionActual) {
        this.animacionActual = animacionActual;
    }
     public boolean isAgachado() {
        return agachado;
    }

    public void setAgachado(boolean agachado) {
        this.agachado = agachado;
    }

    public void verificarColisionesItem(Item item){
        if (!item.isCapturado() && this.obtenerRectangulo().getBoundsInLocal().intersects(item.obtenerRectangulo().getBoundsInLocal())) {
           this.vidas += item.getCantidadVidas(); //aumenta las vidas del jugador
              item.setCapturado(true); //marca el item como capturado
        }
}
}

