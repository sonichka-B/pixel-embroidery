package app.base;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class MainScreen {
    private ImageManager imageManager;
    private MenuPanel menuPanel;
    private SceneManager sceneManager;

    public MainScreen(SceneManager sceneManager){
        this.sceneManager = sceneManager;
    }
    public BorderPane showMainScreen(){
        BorderPane mainMenu = new BorderPane();

        imageManager = new ImageManager();
        menuPanel = new MenuPanel(sceneManager);

        mainMenu.setBackground(new Background(imageManager.backgroundImage()));
        mainMenu.setTop(menuPanel.addToolBar());
        mainMenu.setCenter(name());

        return  mainMenu;
    }
    public Label appName(){
        Label n1 = new Label("Піксельна Вишивка");
        n1.setFont(Font.font("Arial", 70.0));
        n1.setTextFill(Color.WHITE);
        return n1;
    }

    public Label author(){
        Label authorN = new Label("Бордаченко Софія");
        authorN.setFont(Font.font("Arial", 30.0));
        authorN.setTextFill(Color.GRAY);
        return authorN;
    }

    public VBox name(){
        VBox hb = new VBox(30);
        hb.getChildren().addAll(appName(), author());
        hb.setAlignment(Pos.CENTER);
        return hb;
    }
}
