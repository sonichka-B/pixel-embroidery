package app.base;

import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.InputStream;

public class MenuPanel {
    public ToolBar addToolBar(){
        Image nameIcon = new Image(getClass().getResourceAsStream("/images/name-icon.png"));
        ImageView nameIconView = new ImageView(nameIcon);
        nameIconView.setFitWidth(50.0);
        nameIconView.setFitHeight(50.0);
        nameIconView.setPreserveRatio(true);

        Button mainMenuButton = new Button("Головна");
        mainMenuButton.setOnAction(actionEvent -> {
            //go to main menu
        });

        Button createButton = new Button("Створити");
        createButton.setOnAction(actionEvent -> {
        //go to draw/edit page
        });

        Button tutorialButton = new Button("Туторіал");
        tutorialButton.setOnAction(actionEvent -> {
            //open video in front of the main page
        });

        Image settingsIcon = new Image(getClass().getResourceAsStream("/images/settings-icon.jpg"));
        ImageView settingsIconView = new ImageView(settingsIcon);
        settingsIconView.setFitHeight(50.0);
        settingsIconView.setFitWidth(50.0);
        settingsIconView.setPreserveRatio(true);

        Button settingsButton = new Button("",settingsIconView);
        settingsButton.setOnAction(actionEvent -> {
            //open settings
        });
        ToolBar toolBar = new ToolBar(nameIconView, mainMenuButton, createButton, tutorialButton, settingsButton);
        toolBar.setStyle("-fx-background-color: #f4f2f2;"
                + "-fx-spacing: 255;");
        return toolBar;
    }
}
