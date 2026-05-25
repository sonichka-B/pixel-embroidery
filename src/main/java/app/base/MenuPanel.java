package app.base;

import app.create.CreateScreen;
import app.settings.SettingsScreen;
import app.tutorial.TutorialScreen;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class MenuPanel {
    private SettingsScreen settingsScreen;
    private TutorialScreen tutorialScreen;
    private SceneManager sceneManager;

    public MenuPanel(SceneManager sceneManager){
        this.sceneManager = sceneManager;
    }
    public ToolBar addToolBar(){
        Image nameIcon = new Image(getClass().getResourceAsStream("/images/name-icon.png"));
        ImageView nameIconView = new ImageView(nameIcon);
        nameIconView.setFitWidth(50.0);
        nameIconView.setFitHeight(50.0);
        nameIconView.setPreserveRatio(true);

        ToolBar toolBar = new ToolBar(nameIconView, create(), tutorial(), settings());
        toolBar.setStyle("-fx-background-color: rgba(14,13,13,0.57);"
                + "-fx-spacing: 330;");
        return toolBar;
    }
    public ToolBar createToolBar(){
        Image nameIcon = new Image(getClass().getResourceAsStream("/images/name-icon.png"));
        ImageView nameIconView = new ImageView(nameIcon);
        nameIconView.setFitWidth(50.0);
        nameIconView.setFitHeight(50.0);
        nameIconView.setPreserveRatio(true);

        ToolBar toolBar = new ToolBar(nameIconView, mainMenu(), tutorial(), settings());
        toolBar.setStyle("-fx-background-color: rgba(14,13,13,0.57);"
                + "-fx-spacing: 330;");
        return toolBar;
    }

    private Button mainMenu(){
        Button mainMenuButton = new Button("Головна");
        mainMenuButton.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
        mainMenuButton.setOnAction(actionEvent -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Перейти до головної сторінки");
            alert.setHeaderText("Ви впевнені, що хочете перейти на головну сторінку та закрити режим створення орнаменту?");
            alert.setContentText("(орнамент не збережеться!) \n Натисніть 'так' - для підтвердження або 'ні' - для скасування.");
            Optional<ButtonType> result = alert.showAndWait();
            if(result.isPresent() && result.get() == ButtonType.OK){
                sceneManager.switchToMain();
            }

        });
        return mainMenuButton;
    }
    private Button create(){
        Button createButton = new Button("Створити");
        createButton.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
        createButton.setOnAction(actionEvent -> {
            sceneManager.switchToCreate();
        });
        return createButton;
    }
    private Button tutorial(){
        Button tutorialButton = new Button("Туторіал");
        tutorialButton.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
        tutorialButton.setOnAction(actionEvent -> {
            tutorialScreen = new TutorialScreen();
            BorderPane root = tutorialScreen.tutorialWindow();
            Scene setScene = new Scene(root);
            Stage setStage = new Stage();
            setStage.setTitle("Туторіал");
            setStage.setScene(setScene);
            setStage.initModality(Modality.APPLICATION_MODAL); //enable action in main window unless you close settings window
            setStage.show();
        });
        return tutorialButton;
    }
    private Button settings(){
        Image settingsIcon = new Image(getClass().getResourceAsStream("/images/settings-icon.jpg"));
        ImageView settingsIconView = new ImageView(settingsIcon);
        settingsIconView.setFitHeight(50.0);
        settingsIconView.setFitWidth(50.0);
        settingsIconView.setPreserveRatio(true);

        Button settingsButton = new Button("",settingsIconView);
        settingsButton.setOnAction(actionEvent -> {
            settingsScreen = new SettingsScreen();
            BorderPane root = settingsScreen.settingsWindow();
            Scene setScene = new Scene(root);
            Stage setStage = new Stage();
            setStage.setMinWidth(500.0);
            setStage.setMinHeight(250.0);
            setStage.setTitle("Налаштування");
            setStage.setScene(setScene);
            setStage.getIcons().add(settingsIcon);
            setStage.initModality(Modality.APPLICATION_MODAL); //enable action in main window unless you close settings window
            setStage.show();
        });
        return settingsButton;
    }
}
