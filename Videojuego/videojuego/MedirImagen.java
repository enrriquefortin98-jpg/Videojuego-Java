import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MedirImagen extends Application {
    public static void main(String[] args) { launch(args); }
    @Override
    public void start(Stage s) {
        Image img = new Image("file:imagenes/zombie.png");
        System.out.println("zombie: " + img.getWidth() + " x " + img.getHeight());
        System.exit(0);
    }
}
