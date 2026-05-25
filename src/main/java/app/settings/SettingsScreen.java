package app.settings;

import app.base.AudioManager;
import app.base.ImageManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.*;
import javafx.scene.text.TextAlignment;

public class SettingsScreen {
    private ImageManager imageManager;

    public BorderPane settingsWindow(){
        BorderPane box = new BorderPane();
        box.setPrefWidth(500.0);
        imageManager = new ImageManager();
        box.setBackground(new Background(imageManager.settingsBackground()));

        Label title = new Label("Налаштування");
        title.setStyle(" -fx-font-size: 40px; -fx-text-fill: black; -fx-font-weight: bold;");

        VBox titleVBox = new VBox(title, new Separator());
        titleVBox.setAlignment(Pos.TOP_CENTER);
        titleVBox.setPadding(new Insets(20,0,0,0));
        box.setTop(titleVBox);

        Label musicSet = new Label("Музика:");
        musicSet.setTextAlignment(TextAlignment.LEFT);
        musicSet.setStyle(" -fx-font-size: 30px; -fx-text-fill: black; -fx-padding: 20px");

        ToggleButton musicSwitch = new ToggleButton("Вимкнути");
        musicSwitch.setStyle("-fx-font-size: 20px;-fx-padding: 10px;");
        musicSwitch.setOnAction(actionEvent -> {
            isPressed(musicSwitch);
        });
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox hBox = new HBox(musicSet, spacer, musicSwitch);
        hBox.setAlignment(Pos.CENTER);
        hBox.setPadding(new Insets(20, 70, 20, 70));
        box.setCenter(hBox);
        return box;
    }
    public boolean isPressed(ToggleButton b){
        if (b.isSelected() && b.getText().equals("Вимкнути")){
            b.setText("Увімкнути");
            AudioManager.getAudioManager().stopAudio();
            return true;
        }
        else if (b.isSelected() && b.getText().equals("Увімкнути")){
            b.setText("Вимкнути");
            AudioManager.getAudioManager().playAudio();
            return true;
        }
        else return false;
    }
}
