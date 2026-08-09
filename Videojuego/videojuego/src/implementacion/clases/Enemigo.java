package implementacion.clases;

import java.util.HashMap;
import java.util.Random;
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
    private int direccion = 1; // 1 para derecha, -1 para izquierda
    private double velocidad = 1.2;
    private double x, y;
    private String nombreImagen;
    private static final double TAMANO_ENEMIGO = 48;
    private static final int TAMANO_TILE = 38;
    private final Random random = new Random();
    private int objetivoFila = -1;
    private int objetivoCol = -1;
    private double tiempoUltimoCambioDestino = 0;
    private static final double INTERVALO_CAMBIO_DESTINO = 1.4;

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
        this.velocidad = Math.max(1.0, velocidad);
        this.animacionActual = animacionActual;
        this.animaciones = new HashMap<>();
        inicializarAnimaciones();
    }

    public void inicializarAnimaciones() {
        if ("araña".equals(nombreImagen)) {
            Rectangle coordenadasCaminar[] = {
                new Rectangle(47, 47, 94, 93),
                new Rectangle(187, 47, 90, 96),
                new Rectangle(314, 47, 106, 99),
            };
            Animacion animacionCaminar = new Animacion(0.2, juego.imagenes.get("araña"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        } else if ("perro".equals(nombreImagen)) {
            Rectangle coordenadasCaminar[] = {
                new Rectangle(60, 30, 64, 109),
                new Rectangle(190, 30, 73, 110),
                new Rectangle(328, 30, 74, 110),
                new Rectangle(560, 30, 74, 107),
            };
            Animacion animacionCaminar = new Animacion(0.2, juego.imagenes.get("perro"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        } else if ("zombie".equals(nombreImagen)) {
            Rectangle coordenadasCaminar[] = {
                new Rectangle(48, 29, 84, 114),
                new Rectangle(188, 30, 73, 112),
                new Rectangle(320, 30, 92, 111),
                new Rectangle(450, 30, 80, 111),
                new Rectangle(600, 30, 80, 111),
            };
            Animacion animacionCaminar = new Animacion(0.12, juego.imagenes.get("zombie"), coordenadasCaminar);
            animaciones.put("caminar", animacionCaminar);
        }
    }

    public void update(double t) {
        if (objetivoFila < 0 || objetivoCol < 0 || t - tiempoUltimoCambioDestino > INTERVALO_CAMBIO_DESTINO) {
            elegirNuevoDestino();
            tiempoUltimoCambioDestino = t;
        }

        moverHaciaObjetivo();

        double dx = x - (objetivoCol * TAMANO_TILE + TAMANO_TILE / 2.0);
        if (dx > 0) {
            direccion = -1;
        } else if (dx < 0) {
            direccion = 1;
        }

        Animacion anim = animaciones.get(animacionActual);
        if (anim != null) {
            Rectangle frame = anim.calcularFrameActual(t);
            if (frame != null) {
                xImagen = (int) frame.getX();
                yImagen = (int) frame.getY();
                anchoImagen = (int) frame.getWidth();
                altoImagen = (int) frame.getHeight();
            }
        }
    }

    private void elegirNuevoDestino() {
        int filas = juego.getTilemapFilas();
        int columnas = juego.getTilemapColumnas();
        int intentos = 0;

        while (intentos < 40) {
            int fila = random.nextInt(filas);
            int col = random.nextInt(columnas);
            if (juego.esTileTransitable(fila, col)) {
                objetivoFila = fila;
                objetivoCol = col;
                return;
            }
            intentos++;
        }

        objetivoFila = (int) Math.floor((y + TAMANO_ENEMIGO / 2.0) / TAMANO_TILE);
        objetivoCol = (int) Math.floor((x + TAMANO_ENEMIGO / 2.0) / TAMANO_TILE);
    }

    private void moverHaciaObjetivo() {
        if (objetivoFila < 0 || objetivoCol < 0) {
            elegirNuevoDestino();
            return;
        }

        double objetivoX = objetivoCol * TAMANO_TILE + TAMANO_TILE / 2.0;
        double objetivoY = objetivoFila * TAMANO_TILE + TAMANO_TILE / 2.0;
        double movX = objetivoX - x;
        double movY = objetivoY - y;
        double distMovimiento = Math.sqrt(movX * movX + movY * movY);

        if (distMovimiento < 4) {
            elegirNuevoDestino();
            return;
        }

        double pasoX = (movX / distMovimiento) * velocidad;
        double pasoY = (movY / distMovimiento) * velocidad;

        double[][] candidatos = {
            {pasoX, pasoY},
            {pasoX, 0},
            {0, pasoY},
            {pasoX * 0.7, pasoY * 0.7},
            {pasoX * 0.7, -pasoY * 0.7},
            {-pasoX * 0.7, pasoY * 0.7},
            {pasoX, -Math.abs(pasoY)},
            {-Math.abs(pasoX), pasoY}
        };

        for (double[] candidato : candidatos) {
            double nuevoX = x + candidato[0];
            double nuevoY = y + candidato[1];
            if (esPasoValido(nuevoX, nuevoY)) {
                x = nuevoX;
                y = nuevoY;
                return;
            }
        }

        elegirNuevoDestino();
    }

    private boolean esPasoValido(double nuevaX, double nuevaY) {
        double[] puntosX = {nuevaX + 6, nuevaX + TAMANO_ENEMIGO / 2.0, nuevaX + TAMANO_ENEMIGO - 6};
        double[] puntosY = {nuevaY + 6, nuevaY + TAMANO_ENEMIGO / 2.0, nuevaY + TAMANO_ENEMIGO - 6};

        for (double px : puntosX) {
            for (double py : puntosY) {
                if (implementacion.juego.esObstaculo(px, py)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void render(GraphicsContext gc) {
        Image imagen = juego.imagenes.get(nombreImagen);
        if (imagen != null) {
            if (anchoImagen <= 0 || altoImagen <= 0) {
                gc.drawImage(imagen, x, y);
                return;
            }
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
