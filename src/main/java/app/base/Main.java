package app.base;

import app.create.CreateScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Main extends Application {
    private SceneManager sceneManager;
    private ImageManager imageManager;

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
        sceneManager = new SceneManager();

        stage.setScene(sceneManager.getScene());

        AudioManager.getAudioManager().playAudio();

        stage.show();
    }
}
