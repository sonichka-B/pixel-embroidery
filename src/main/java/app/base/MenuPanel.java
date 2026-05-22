package app.base;

import app.create.CreateScreen;
import app.settings.SettingsScreen;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.ToolBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MenuPanel {
    private SettingsScreen settingsScreen;
    private ImageManager imageManager;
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
            Stage warnStage  =  new Stage();
            warnStage.setScene(new Scene(warningWindow(warnStage)));
            warnStage.setTitle("Перейти до головної сторінки");
            warnStage.initModality(Modality.APPLICATION_MODAL);
            warnStage.show();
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
            //open video in front of the main page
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
            setStage.setTitle("Налаштування");
            setStage.setScene(setScene);
            setStage.getIcons().add(settingsIcon);
            setStage.initModality(Modality.APPLICATION_MODAL); //enable action in main window unless you close settings window
            setStage.show();
        });
        return settingsButton;
    }

    private BorderPane warningWindow(Stage stage){
        BorderPane box = new BorderPane();
        imageManager = new ImageManager();
        box.setBackground(new Background(imageManager.settingsBackground()));

        Label text = new Label("Ви впевнені, що хочете перейти на головну сторінку та закрити режим створення орнаменту?");
        text.setStyle("-fx-text-fill: black; -fx-font-size: 20px; -fx-padding: 20px;");

        Label warn = new Label( "(орнамент не збережеться!)");
        warn.setStyle("-fx-text-fill: red; -fx-font-size: 30px; -fx-padding: 10px; -fx-font-weight: bold;");

        Label textHint = new Label("Натисніть 'так' - для підтвердження або 'ні' - для скасування.");
        textHint.setStyle("-fx-text-fill: black; -fx-font-size: 20px; -fx-padding: 10px;");

        VBox textBox = new VBox(10);
        textBox.setAlignment(Pos.CENTER);
        textBox.getChildren().addAll(text, warn, textHint);

        ButtonBar buttonBar = new ButtonBar();
        buttonBar.setPadding(new Insets(0, 20.0, 20.0, 0));
        Button yesButton = new Button("Так");
        yesButton.setStyle("-fx-font-size: 20px;");
        yesButton.setOnAction(actionEvent -> {
            sceneManager.switchToMain();
            stage.close();
        });
        ButtonBar.setButtonData(yesButton, ButtonBar.ButtonData.YES);

        Button noButton = new Button("Ні");
        noButton.setStyle("-fx-font-size: 20px;");
        noButton.setOnAction(actionEvent -> {
            stage.close();
        });
        ButtonBar.setButtonData(noButton, ButtonBar.ButtonData.NO);

        buttonBar.getButtons().addAll(yesButton, noButton);

        box.setCenter(textBox);
        box.setBottom(buttonBar);
        return box;
    }
}
