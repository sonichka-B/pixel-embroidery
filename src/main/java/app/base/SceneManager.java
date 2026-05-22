package app.base;

import app.create.CreateScreen;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class SceneManager {
    private Scene scene;

    public SceneManager(){
        MainScreen mainScreen = new MainScreen(this);
        this.scene = new Scene(mainScreen.showMainScreen());
    }

    public Scene getScene() {
        return scene;
    }

    public void switchToMain(){
        MainScreen mainScreen = new MainScreen(this);
        scene.setRoot(mainScreen.showMainScreen());
    }
    public void switchToCreate(){
        CreateScreen createScreen = new CreateScreen(SceneManager.this);
        scene.setRoot(createScreen.createWindow());
    }
}
