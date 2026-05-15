package app.base;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Main extends Application {
    ImageManager imageManager = new ImageManager();
    AudioManager audioManager = new AudioManager();
    MenuPanel menuPanel = new MenuPanel();
    Scene scene;
    public static void main(String[] args) {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Ukrainian embroidery application | Bordachenko Sofiia");
        stage.setHeight(800.0);
        stage.setWidth(1400.0);
        stage.getIcons().add(imageManager.icon());

        BorderPane root = new BorderPane();
        scene = new Scene(root);
        stage.setScene(scene);

        audioManager.playAudio();

        root.setBackground(new Background(imageManager.backgroundImage()));
        root.setTop(menuPanel.addToolBar());
        stage.show();
    }
}
