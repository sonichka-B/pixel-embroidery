package app.base;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Main extends Application {
    MainScreen mainScreen;
    private ImageManager imageManager;
    private Scene scene;

    public static void main(String[] args) {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Ukrainian embroidery application | Bordachenko Sofiia");
        stage.setHeight(800.0);
        stage.setWidth(1400.0);

        imageManager = new ImageManager();
        stage.getIcons().add(imageManager.icon());

        scene = new Scene(currentScene());
        stage.setScene(scene);

        AudioManager.getAudioManager().playAudio();

        stage.show();
    }

    private BorderPane currentScene(){
       BorderPane borderPane = new BorderPane();
       return  borderPane;
    }
}
