package implementacion.clases;

import java.util.HashMap;
import implementacion.juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;


public class Enemigo {
   
    private HashMap<String, Animacion> animaciones; 
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;
    private String animacionActual;
    private int direccion=1; //1 para derecha, -1 para izquierda
    private double velocidad = 2;
    private double x, y;
    private String nombreImagen;
 
    public int getDireccion() {
        return direccion;
    }

    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }

    public Enemigo(double x, double y, String nombreImagen, int velocidad, String animacionActual) {
        this.x = x;
        this.y = y;
        this.nombreImagen = nombreImagen;
        this.velocidad = velocidad;
        this.animacionActual = animacionActual;
        this.animaciones = new HashMap<String, Animacion>();
        inicializarAnimaciones();
    }

    public void inicializarAnimaciones() {
        if ("araña".equals(nombreImagen)) {
            // Coordenadas para araña
            Rectangle coordenadasCaminar[] = {
                new Rectangle(47, 47, 94, 93),
                new Rectangle(187, 47, 90, 96),
                new Rectangle(314, 47, 106, 99),
            };
            Animacion animacionCaminar = new Animacion(0.2, juego.imagenes.get("araña"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        } else if ("perro".equals(nombreImagen)) {
            // Asumir coordenadas similares para perro, ajustar si es necesario
            Rectangle coordenadasCaminar[] = {
                new Rectangle(60, 30, 64, 109),
                new Rectangle(190, 30, 73, 110),
                new Rectangle(328, 30, 74, 110),
                new Rectangle(560, 30, 74, 107),
            };
            Animacion animacionCaminar = new Animacion(0.2, juego.imagenes.get("perro"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        } else if ("zombie".equals(nombreImagen)) {
            // Sprite sheet: 1408x768, 11 cols x 6 rows, cada frame 128x128
            // Primera fila (y=0): animacion de caminar
            Rectangle coordenadasCaminar[] = {
                new Rectangle(48,   29, 84, 114),
                new Rectangle(188, 30, 73, 112),
                new Rectangle(320, 30, 92, 111),
                new Rectangle(450, 30, 80, 111),
                new Rectangle(600, 30, 80, 111),
                
            };
            Animacion animacionCaminar = new Animacion(0.12, juego.imagenes.get("zombie"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        }
    }

    public void update(double playerX, double playerY, double t) {
        // Mover hacia el jugador
        double dx = playerX - x;
        double dy = playerY - y;
        double dist = Math.sqrt(dx * dx + dy * dy);
        if (dist > 0) {
            double nuevoX = x + (dx / dist) * velocidad;
            double nuevoY = y + (dy / dist) * velocidad;

            // Verificar colisión, asumiendo anchoImagen y altoImagen
            if (!implementacion.juego.esObstaculo(nuevoX, nuevoY) && 
                !implementacion.juego.esObstaculo(nuevoX + 64, nuevoY) && 
                !implementacion.juego.esObstaculo(nuevoX, nuevoY + 64) && 
                !implementacion.juego.esObstaculo(nuevoX + 64, nuevoY + 64)) {
                x = nuevoX;
                y = nuevoY;
            }
        }

        // Calcular dirección basada en movimiento
        if (dx > 0) {
            direccion = 1;
        } else if (dx < 0) {
            direccion = -1;
        }

        // Calcular frame de animación
        Animacion anim = animaciones.get(animacionActual);
        if (anim != null) {
            Rectangle frame = anim.calcularFrameActual(t);
            xImagen = (int) frame.getX();
            yImagen = (int) frame.getY();
            anchoImagen = (int) frame.getWidth();
            altoImagen = (int) frame.getHeight();
        }
    }

    public void render(GraphicsContext gc) {
        Image imagen = juego.imagenes.get(nombreImagen);
        if (imagen != null) {
            if (direccion == -1) {
                gc.drawImage(imagen, xImagen + anchoImagen, yImagen, -anchoImagen, altoImagen, x, y, anchoImagen, altoImagen);
            } else {
                gc.drawImage(imagen, xImagen, yImagen, anchoImagen, altoImagen, x, y, anchoImagen, altoImagen);
            }
        }
    }
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }
    
}