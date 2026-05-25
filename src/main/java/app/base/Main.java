package app.base;

import app.create.CreateScreen;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.Optional;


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
        stage.setResizable(false);

        imageManager = new ImageManager();
        stage.getIcons().add(imageManager.icon());
        sceneManager = new SceneManager();

        stage.setScene(sceneManager.getScene());

        AudioManager.getAudioManager().playAudio();

        stage.setOnCloseRequest(windowEvent -> {
            windowEvent.consume();

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Вихід з програми");
            alert.setHeaderText("Ви впевнені, що хочете вийти?");
            alert.setContentText("Усі незбережені зміни вашого орнаменту будуть втрачені.");
            Optional<ButtonType> result = alert.showAndWait();
            if(result.isPresent() && result.get() == ButtonType.OK){
                Platform.exit();
                System.exit(0);
            }
        });

        stage.show();
    }
}
