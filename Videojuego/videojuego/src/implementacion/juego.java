package implementacion;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.io.*;

//import implementacion.clases.Enemigo;
import implementacion.clases.Item;
import implementacion.clases.JugadorAnimado;
import implementacion.clases.Tile;
import implementacion.clases.Enemigo;
import implementacion.clases.Proyectil;


public class juego extends Application{
    private GraphicsContext graficos;
    private Group root;
    private Scene escena;
    private Canvas lienzo;
    private JugadorAnimado jugadorAnimado;
    private Stage ventanaPrincipal;
    public static boolean arriba;
    public static boolean abajo;
    public static boolean izquierda;
    public static boolean derecha;
    public static HashMap<String, Image> imagenes;
    private static ArrayList<Tile> tiles = new ArrayList<>(); 
   // private ArrayList<Enemigo> enemigos = new ArrayList<>();
    //private Image enemigoImg;
   // private long lastSpawn = 0;
    private ArrayList<Item> items = new ArrayList<>();

    private double camX = 0;
    private double camY = 0;

    private ArrayList<Enemigo> enemigos;
    private ArrayList<Proyectil> proyectiles;
    private boolean perroAgregado = false;
    private final String[] ordenEnemigos = {"araña", "perro", "zombie"};
    private int indiceSiguienteEnemigo = 0;
    private int vidas = 3;
    private boolean gameOver = false;
    private int puntuacion = 0;
    private boolean zombieAgregado = false;
    private double tiempoUltimoDanoPared = -2.0;
    private boolean puntuacionVerificada = false;
    private String nombreJugador = "Jugador";
    private AnimationTimer animationTimer;
    // Cambia este valor para ajustar el tamaño del logo en la pantalla de inicio
    private static final double LOGO_SCALE = 0.15;

    private static int tilemap[][]={ 
        {5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,5,5,5,5,5,5,9,9,9,5,5,5,5,5,5,9,9,9,5,5,5,5,9,9,9,5},
        {5,9,9,9,5,5,5,5,5,5,9,9,9,5,5,5,5,5,5,9,9,9,5,5,5,5,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,5,5,5,9,9,9,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,9,9,9,5},
        {5,5,5,5,9,9,9,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,5,5,5,5,9,9,9,5,5,5,5,5,5,5,5,9,9,9,5,5,5,5,5,5,5,9,9,9,5},
        {5,5,5,5,5,9,9,9,5,5,5,5,5,5,5,5,9,9,9,5,5,5,5,5,5,5,9,9,9,5},
        {5,5,5,5,5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,5,5,5,5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5},
        {5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5},
    };




 public static void main(String[] args) throws Exception {
        launch(args);
    }

 @Override
public void start(Stage ventana) throws Exception {
    ventanaPrincipal = ventana;
    if (imagenes == null) imagenes = new HashMap<String, Image>();
    cargarImagenes(); // precargar logo para pantalla inicio
    mostrarPantallaInicio(ventana);
}

    private void mostrarPantallaInicio(Stage ventana) {
        VBox root = new VBox(12);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #1a1a2e;");

        Label titulo = new Label("ADVENTURE");
        titulo.setStyle("-fx-font-size: 38px; -fx-text-fill: #e94560; -fx-font-weight: bold;");

        final Image logoImg = imagenes.get("logo");
        final ImageView ivLogo = new ImageView();
        if (logoImg != null) {
            ivLogo.setImage(logoImg);
            ivLogo.setPreserveRatio(true);
            double initW = (logoImg.getWidth() > 0) ? logoImg.getWidth() * LOGO_SCALE : 120;
            ivLogo.setFitWidth(initW);
        }
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER);
        if (logoImg != null) header.getChildren().add(ivLogo);
        header.getChildren().add(titulo);

        Label tituloLista = new Label("TOP 10 PUNTUACIONES");
        tituloLista.setStyle("-fx-font-size: 15px; -fx-text-fill: gold; -fx-font-weight: bold;");

        VBox listaBox = new VBox(4);
        listaBox.setPadding(new Insets(10, 20, 10, 20));
        listaBox.setStyle("-fx-background-color: #16213e; -fx-border-color: #e94560; -fx-border-width: 1;");

        List<String[]> puntajes = leerPuntuaciones();
        if (puntajes.isEmpty()) {
            Label vacia = new Label("Aun no hay puntuaciones registradas");
            vacia.setStyle("-fx-text-fill: #aaaaaa; -fx-font-size: 12px;");
            listaBox.getChildren().add(vacia);
        } else {
            for (int i = 0; i < puntajes.size(); i++) {
                String[] p = puntajes.get(i);
                Label entrada = new Label((i + 1) + ".  " + p[0] + "  -  " + p[1].trim() + " pts");
                entrada.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-font-family: monospace;");
                listaBox.getChildren().add(entrada);
            }
        }

        Label lblNombre = new Label("Tu nombre:");
        lblNombre.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

        TextField campoNombre = new TextField();
        campoNombre.setPromptText("Ingresa tu nombre...");
        campoNombre.setMaxWidth(260);
        campoNombre.setStyle(
            "-fx-background-color: #16213e; -fx-text-fill: white; " +
            "-fx-border-color: #e94560; -fx-border-width: 1; -fx-font-size: 13px;");

        Button btnStart = new Button("  START  ");
        btnStart.setStyle(
            "-fx-background-color: #e94560; -fx-text-fill: white; " +
            "-fx-font-size: 20px; -fx-padding: 8 30; -fx-font-weight: bold; -fx-cursor: hand;");
        btnStart.setOnAction(e -> {
            nombreJugador = campoNombre.getText().trim();
            if (nombreJugador.isEmpty()) nombreJugador = "Jugador";
            try {
                inicializarComponentes();
                ventana.setScene(escena);
                root.requestFocus();
                gestionEventos();
                cicloJuego();
            } catch (Throwable ex) {
                ex.printStackTrace();
                System.err.println("Error al iniciar el juego: " + ex.getMessage());
            }
        });

        root.getChildren().addAll(header, tituloLista, listaBox, lblNombre, campoNombre, btnStart);

        Scene escenaInicio = new Scene(root, 700, 500);
        ventana.setScene(escenaInicio);
        ventana.setResizable(true);
        ventana.setMinWidth(400);
        ventana.setMinHeight(350);
        ventana.show();
    }

    private List<String[]> leerPuntuaciones() {
        File archivo = new File("puntuaciones.txt");
        List<String[]> lista = new ArrayList<>();
        if (archivo.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] partes = linea.split(",", 2);
                    if (partes.length == 2) {
                        try { Integer.parseInt(partes[1].trim()); lista.add(partes); }
                        catch (NumberFormatException ignored) {}
                    }
                }
            } catch (IOException e) { e.printStackTrace(); }
        }
        lista.sort((a, b) -> Integer.parseInt(b[1].trim()) - Integer.parseInt(a[1].trim()));
        return lista;
    }

    public void cicloJuego(){
        if (animationTimer != null) animationTimer.stop();
        long tiempoInicial=System.nanoTime();
        animationTimer = new AnimationTimer() {
            //este metodo se ejecuta aproximadamente 60 veces por segundo 60FPS
            @Override
            public void handle(long tiempoActual) {
            double t =(tiempoActual-tiempoInicial)/1000000000.0;
                actualizarEstado(t);
                pintar();
            }
            
        };
        animationTimer.start();//Empieza el ciclo del juego
        
    }

    public void actualizarEstado(double t){
        if (gameOver) return;
        
        // Verificar colisión con items
        for (int i = items.size() - 1; i >= 0; i--) {
            Item item = items.get(i);
            jugadorAnimado.verificarColisionesItem(item);
            if (item.isCapturado()) {
                puntuacion++;
                items.remove(i);
                generarItem();
            }
        }
        
        jugadorAnimado.calcularFrame(t);
        jugadorAnimado.mover();

        // Daño al jugador por chocar con pared/obstáculo
        if (jugadorAnimado.golpeoObstaculo && (t - tiempoUltimoDanoPared) > 1.5) {
            tiempoUltimoDanoPared = t;
            vidas--;
            if (vidas <= 0) {
                gameOver = true;
                if (!puntuacionVerificada) { puntuacionVerificada = true; verificarYGuardarPuntuacion(); }
                mostrarPantallaGameOver();
            } else {
                jugadorAnimado.setX(150);
                jugadorAnimado.setY(500);
            }
        }

        actualizarCamara();
        // fondo.mover(); // Comentado para no mover el fondo

        // Actualizar enemigos
        for (Enemigo e : enemigos) {
            e.update(t);
        }

        // Actualizar proyectiles
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil p = proyectiles.get(i);
            p.update();
            if (!p.isActivo()) {
                proyectiles.remove(i);
            }
        }

        // Colisión proyectiles con enemigos
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil p = proyectiles.get(i);
            for (int j = enemigos.size() - 1; j >= 0; j--) {
                Enemigo e = enemigos.get(j);
                if (p.getX() < e.getX() + 80 && p.getX() + 20 > e.getX() &&
                    p.getY() < e.getY() + 80 && p.getY() + 20 > e.getY()) {
                    proyectiles.remove(i);
                    enemigos.remove(j);
                    if (enemigos.isEmpty()) {
                        enemigos.add(crearSiguienteEnemigo());
                    }
                    break;
                }
            }
        }
        
        // Colisión jugador con enemigos
        for (Enemigo e : enemigos) {
            if (jugadorAnimado.getX() < e.getX() + 64 && 
                jugadorAnimado.getX() + 50 > e.getX() &&
                jugadorAnimado.getY() < e.getY() + 64 && 
                jugadorAnimado.getY() + 50 > e.getY()) {
                vidas--;
                if (vidas <= 0) {
                    gameOver = true;
                    if (!puntuacionVerificada) { puntuacionVerificada = true; verificarYGuardarPuntuacion(); }
                    mostrarPantallaGameOver();
                } else {
                    jugadorAnimado.setX(150);
                    jugadorAnimado.setY(500);
                }
            }
        }
    } 

    public void actualizarCamara() {
        double playerCenterX = jugadorAnimado.getX() + jugadorAnimado.getAnchoImagen() / 2.0;
        double playerCenterY = jugadorAnimado.getY() + jugadorAnimado.getAltoImagen() / 2.0;
        double mapWidth = tilemap[0].length * 38;
        double mapHeight = tilemap.length * 38;

        double targetCamX = playerCenterX - ANCHO_ORIGINAL / 2.0;
        double targetCamY = playerCenterY - ALTO_ORIGINAL / 2.0;

        double maxCamX = Math.max(0, mapWidth - ANCHO_ORIGINAL);
        double maxCamY = Math.max(0, mapHeight - ALTO_ORIGINAL);

        camX = Math.max(0, Math.min(targetCamX, maxCamX));
        camY = Math.max(0, Math.min(targetCamY, maxCamY));
    }

    public void inicializarComponentes(){
        //aqui se inicializan los objetos del juego
    if (imagenes == null) imagenes = new HashMap<String, Image>();
    cargarImagenes();
   
    double[] posJugador = obtenerPosicionValidaEnTile5(32, 32);
    jugadorAnimado = new JugadorAnimado((int) posJugador[0], (int) posJugador[1], "hombre", 3, 0,"descanso");
    items.clear();
    inicializarTiles();
    generarItem();

    enemigos = new ArrayList<>();
    proyectiles = new ArrayList<>();
    indiceSiguienteEnemigo = 0;
    enemigos.add(crearSiguienteEnemigo());

    root = new Group();
    escena = new Scene(root, 700, 500);
    lienzo = new Canvas(700, 500);
    escena.widthProperty().addListener((obs, oldV, newV) -> lienzo.setWidth(newV.doubleValue()));
    escena.heightProperty().addListener((obs, oldV, newV) -> lienzo.setHeight(newV.doubleValue()));
    root.getChildren().add(lienzo);
    graficos = lienzo.getGraphicsContext2D();
   
    }

    public static boolean esObstaculo(double x, double y) {
        int fila = (int) (y / 38);
        int col = (int) (x / 38);
        if (fila >= 0 && fila < tilemap.length && col >= 0 && col < tilemap[0].length) {
            return tilemap[fila][col] != 9; // Sólo tile 9 es transitable
        }
        return true; // fuera del mapa = obstáculo
    }

    public static boolean esTileTransitable(int fila, int col) {
        if (fila >= 0 && fila < tilemap.length && col >= 0 && col < tilemap[0].length) {
            return tilemap[fila][col] == 9;
        }
        return false;
    }

    public static int getTilemapFilas() {
        return tilemap.length;
    }

    public static int getTilemapColumnas() {
        return tilemap[0].length;
    }

    public static int getAnchoMapaPixels() {
        return tilemap[0].length * 38;
    }

    public static int getAltoMapaPixels() {
        return tilemap.length * 38;
    }

    private double[] obtenerPosicionValidaEnTile5(double anchoObjeto, double altoObjeto) {
        java.util.Random random = new java.util.Random();
        double x, y;
        boolean valido;
        do {
            valido = true;
            x = random.nextDouble() * (tilemap[0].length * 38 - anchoObjeto);
            y = random.nextDouble() * (tilemap.length * 38 - altoObjeto);
            if (esObstaculo(x, y) || esObstaculo(x + anchoObjeto, y) ||
                esObstaculo(x, y + altoObjeto) || esObstaculo(x + anchoObjeto, y + altoObjeto)) {
                valido = false;
            }
        } while (!valido);
        return new double[]{x, y};
    }

    public void generarItem() {
        double[] pos = obtenerPosicionValidaEnTile5(30, 30);
        items.add(new Item((int)pos[0], (int)pos[1], "item", 0, 1));
    }

    private Enemigo crearSiguienteEnemigo() {
        String tipo = ordenEnemigos[indiceSiguienteEnemigo % ordenEnemigos.length];
        indiceSiguienteEnemigo++;
        return crearEnemigoDeTipo(tipo);
    }

    private Enemigo crearEnemigoDeTipo(String tipo) {
        double[] pos = obtenerPosicionValidaEnTile5(64, 64);
        return new Enemigo(pos[0], pos[1], tipo, 1, "caminar");
    }

    public static void inicializarTiles(){
        tiles = new ArrayList<Tile>();
        for (int i = 0; i < tilemap.length; i++) {
            for (int j = 0; j < tilemap[i].length; j++) {
                if (tilemap[i][j] != 0) {
                   tiles.add(new Tile (tilemap[i][j], j * 38, i * 38, "tilemap", 0, 38, 38)); // No crear un tile para el valor 0)
                }     
            }
        }
    }

public void cargarImagenes(){

    imagenes.put("tilemap",
        new Image("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\tilemap.png"));

    imagenes.put("hombre",  cargarImagenConTransparencia("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\hombre.png", Color.LIGHTGRAY, 0.3));
    imagenes.put("araña",  cargarImagenConTransparencia("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\araña.png", Color.LIGHTGRAY, 0.3));
    imagenes.put("perro",  cargarImagenConTransparencia("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\perro.png", Color.LIGHTGRAY, 0.3));
    imagenes.put("zombie", cargarImagenConTransparencia("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\zoombie.png", Color.LIGHTGRAY, 0.3));
    imagenes.put("proyectil",  new Image("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\proyectil.png"));
    imagenes.put("item",
        new Image("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\item.png"));
    imagenes.put("logo",
        new Image("file:c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\logo.png"));
    
}

private Image cargarImagenConTransparencia(String ruta, Color colorClave, double tolerancia) {
    Image original = new Image(ruta, false);
    if (original.isError() || original.getWidth() == 0 || original.getHeight() == 0) {
        System.err.println("ERROR: No se pudo cargar la imagen: " + ruta);
        if (original.getException() != null) original.getException().printStackTrace();
        return original; // devolver imagen original aunque falle
    }
    int ancho = (int) original.getWidth();
    int alto = (int) original.getHeight();
    WritableImage transparente = new WritableImage(ancho, alto);
    PixelReader lector = original.getPixelReader();
    PixelWriter escritor = transparente.getPixelWriter();

    for (int y = 0; y < alto; y++) {
        for (int x = 0; x < ancho; x++) {
            Color color = lector.getColor(x, y);
            double dr = Math.abs(color.getRed() - colorClave.getRed());
            double dg = Math.abs(color.getGreen() - colorClave.getGreen());
            double db = Math.abs(color.getBlue() - colorClave.getBlue());
            if (dr <= tolerancia && dg <= tolerancia && db <= tolerancia) {
                escritor.setColor(x, y, Color.TRANSPARENT);
            } else {
                escritor.setColor(x, y, color);
            }
        }
    }
    return transparente;
}

// Define estas constantes al inicio de tu clase 'juego' para mayor claridad
private static final double ANCHO_ORIGINAL = 700.0;
private static final double ALTO_ORIGINAL = 500.0;


// ...

public void pintar() {
    // 1. Limpiar el lienzo completo antes de dibujar
    graficos.clearRect(0, 0, lienzo.getWidth(), lienzo.getHeight());

    // Fondo oscuro solido para que no se vea negro transparente
    graficos.setFill(new Color(0.12, 0.12, 0.20, 1.0));
    graficos.fillRect(0, 0, lienzo.getWidth(), lienzo.getHeight());

    // 2. Calcular las dimensiones y la escala de la ventana actual
    double anchoVentana = lienzo.getWidth();
    double altoVentana = lienzo.getHeight();
    
    // Calculamos las escalas potenciales para ancho y alto
    double escalaX = anchoVentana / ANCHO_ORIGINAL;
    double escalaY = altoVentana / ALTO_ORIGINAL;
    
    // El TRUCO: Usamos la escala MÁS PEQUEÑA para mantener la proporción.
    double escalaUniforme = Math.min(escalaX, escalaY);
    
    // 3. Calcular la posición de dibujo centrado
    double nuevoAncho = ANCHO_ORIGINAL * escalaUniforme;
    double nuevoAlto = ALTO_ORIGINAL * escalaUniforme;
    
    // Centramos el área de dibujo en el lienzo
    double xOffset = (anchoVentana - nuevoAncho) / 2.0;
    double yOffset = (altoVentana - nuevoAlto) / 2.0;

    // 4. Aplicar transformaciones para el escalado y el centrado
    graficos.save(); // Guardar el estado limpio del GraphicsContext

    // Mover el punto de origen al centro calculado y aplicar la escala uniforme
    graficos.translate(xOffset, yOffset); 
    graficos.scale(escalaUniforme, escalaUniforme);
    graficos.translate(-camX, -camY);

    // Nota: El fondo debe cubrir todo el área de juego. Asegúrate de que las
    // imágenes del fondo y su posición cubran desde (0,0) hasta (700,500).
    // fondo.pintar(graficos); // Comentado para mostrar solo el tilemap
    
    // Dibujamos los tiles
    for (int i = 0; i < tiles.size(); i++) {
        tiles.get(i).pintar(graficos);
    }
    
    // Dibujamos el jugador
    jugadorAnimado.pintar(graficos);
    
    // Dibujamos los items
    for (Item it : items) {
        it.pintar(graficos);
    }

    // Dibujamos los enemigos
    for (Enemigo e : enemigos) {
        e.render(graficos);
    }

    // Dibujamos los proyectiles
    for (Proyectil p : proyectiles) {
        p.render(graficos);
    }
    
    // Dibujamos la UI (en coordenadas de cámara, fijas en pantalla)
    graficos.restore();
    graficos.save();
    graficos.translate(xOffset, yOffset);
    graficos.scale(escalaUniforme, escalaUniforme);
    graficos.setFont(javafx.scene.text.Font.font("Arial", 12));
    graficos.setFill(Color.WHITE);
    graficos.fillText("Vidas: " + vidas + "   Puntuación: " + puntuacion, 10, 15);

    // GAME OVER
    if (gameOver) {
        graficos.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 60));
        graficos.setFill(Color.RED);
        graficos.fillText("GAME OVER", ANCHO_ORIGINAL / 2.0 - 180, ALTO_ORIGINAL / 2.0);
    }
    // ---------------------------------------------------------------------

    // 5. Restaurar el estado original
    // Esto es muy importante para que el escalado no se acumule en cada frame.
    graficos.restore();

    // Opcional: Dibujar las barras negras (Pillarboxing)
    // Esto rellena el espacio extra con un color sólido para que se vea más limpio.
    graficos.setFill(javafx.scene.paint.Color.BLACK);
    // Barra superior o inferior
    if (yOffset > 0) {
        graficos.fillRect(0, 0, anchoVentana, yOffset);
        graficos.fillRect(0, altoVentana - yOffset, anchoVentana, yOffset);
    }
    // Barra izquierda o derecha
    if (xOffset > 0) {
        graficos.fillRect(0, 0, xOffset, altoVentana);
        graficos.fillRect(anchoVentana - xOffset, 0, xOffset, altoVentana);
    }
}





    private void mostrarPantallaGameOver() {
        javafx.application.Platform.runLater(() -> {
            if (animationTimer != null) animationTimer.stop();

            VBox panelGO = new VBox(20);
            panelGO.setPadding(new Insets(40));
            panelGO.setAlignment(Pos.CENTER);
            panelGO.setStyle("-fx-background-color: #1a1a2e;");

            Label titulo = new Label("GAME OVER");
            titulo.setStyle("-fx-font-size: 70px; -fx-text-fill: #e94560; -fx-font-weight: bold;");

            Label lblPuntuacion = new Label("Puntuaci\u00f3n: " + puntuacion);
            lblPuntuacion.setStyle("-fx-font-size: 28px; -fx-text-fill: gold;");

            Button btnReiniciar = new Button("  REINICIAR  ");
            btnReiniciar.setStyle(
                "-fx-background-color: #e94560; -fx-text-fill: white; " +
                "-fx-font-size: 20px; -fx-padding: 10 30; -fx-font-weight: bold;");
            btnReiniciar.setOnAction(e -> {
                vidas = 3; puntuacion = 0; gameOver = false;
                puntuacionVerificada = false; perroAgregado = false; zombieAgregado = false;
                tiempoUltimoDanoPared = -2.0;
                arriba = false; abajo = false; izquierda = false; derecha = false;
                proyectiles.clear(); enemigos.clear();
                inicializarComponentes();
                ventanaPrincipal.setScene(escena);
                gestionEventos();
                cicloJuego();
            });

            Button btnSalir = new Button("  SALIR  ");
            btnSalir.setStyle(
                "-fx-background-color: #555555; -fx-text-fill: white; " +
                "-fx-font-size: 20px; -fx-padding: 10 30; -fx-font-weight: bold;");
            btnSalir.setOnAction(e -> javafx.application.Platform.exit());

            panelGO.getChildren().addAll(titulo, lblPuntuacion, btnReiniciar, btnSalir);
            Scene escenaGameOver = new Scene(panelGO, 700, 500);
            ventanaPrincipal.setScene(escenaGameOver);
        });
    }

    private void verificarYGuardarPuntuacion() {
        File archivo = new File("puntuaciones.txt");
        List<String[]> lista = leerPuntuaciones();

        boolean entraTop10 = puntuacion > 0 &&
            (lista.size() < 10 || puntuacion > Integer.parseInt(lista.get(lista.size() - 1)[1].trim()));

        if (entraTop10) {
            lista.add(new String[]{nombreJugador, String.valueOf(puntuacion)});
            lista.sort((a, b) -> Integer.parseInt(b[1].trim()) - Integer.parseInt(a[1].trim()));
            if (lista.size() > 10) lista = lista.subList(0, 10);

            try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
                for (String[] p : lista) pw.println(p[0] + "," + p[1]);
            } catch (IOException e) { e.printStackTrace(); }
        }
    }

    public void gestionEventos(){
        //aqui se gestionan los eventos del juego
        // Por ejemplo, se pueden agregar manejadores de eventos para el mouse o el teclado
    
      escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
            //El metodo Handle se ejecuta cada vez que se presiona una tecla   

        @Override
        public void handle(KeyEvent event) {
           
            switch (event.getCode().toString()) {
                case "RIGHT":
                    derecha = true;
                    jugadorAnimado.setDireccion(1);
                    jugadorAnimado.setAnimacionActual("correr");
                    break;
                case "LEFT":
                    izquierda = true;
                    jugadorAnimado.setDireccion(-1);
                    jugadorAnimado.setAnimacionActual("correr");
                    break;
               case "UP":
                    arriba = true;
                    //jugadorAnimado.saltar();
                    break;          
                case "DOWN":
                   abajo = true;
                    //jugadorAnimado.setAgachado(true);
                    break;
                case "SPACE":
                    // Disparar proyectil
                    double dirX = 0, dirY = 0;
                    if (derecha) dirX = 5;
                    else if (izquierda) dirX = -5;
                    else if (arriba) dirY = -5;
                    else if (abajo) dirY = 5;
                    else dirX = jugadorAnimado.getDireccion() * 5; // Si no se mueve, usar dirección actual
                    proyectiles.add(new Proyectil(jugadorAnimado.getX() + 20, jugadorAnimado.getY() + 20, dirX, dirY, imagenes.get("proyectil")));
                    break;
            }
        }
      });
    
        escena.setOnKeyReleased(new EventHandler<KeyEvent>() {
            //El metodo Handle se ejecuta cada vez que se suelta una tecla
            @Override
            public void handle(KeyEvent event) {
                switch (event.getCode().toString()) {
                    case "RIGHT":
                        derecha = false;
                        jugadorAnimado.setAnimacionActual("descanso");
                        break;
                    case "LEFT":
                        izquierda = false;
                        jugadorAnimado.setAnimacionActual("descanso");
                        break;
                    case "UP":
                        arriba = false;
                        //jugadorAnimado.setAnimacionActual("descanso");
                        break;          
                    case "DOWN":
                        abajo = false;  
                        //jugadorAnimado.setAgachado(false);
                        break;
                    case "SPACE":
                        // no hacemos nada especial al soltar espacio
                        break;
                    default:
                        break;
                }
            }
        });
    }
}

