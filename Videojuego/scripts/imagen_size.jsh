import javax.imageio.ImageIO;
import java.io.File;
var img = ImageIO.read(new File("c:\\Users\\user17\\Desktop\\video juego\\Videojuego\\videojuego\\imagenes\\hombre.png"));
System.out.println(img.getWidth() + " x " + img.getHeight());
