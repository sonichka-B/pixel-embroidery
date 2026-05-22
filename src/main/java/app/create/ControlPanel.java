package app.create;

import app.base.ImageManager;
import app.data.EmbroideryGrid;
import app.data.FileIOManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ControlPanel {
    private ImageManager imageManager;
    private EmbroideryGrid grid;
    private GridCanvas gridCanvas;
    private FileIOManager fileIOManager;

    public ControlPanel(EmbroideryGrid grid, GridCanvas gridCanvas){
        this.grid = grid;
        this.gridCanvas = gridCanvas;
    }

    public HBox addControlPanel(){
        HBox mainHBox = new HBox(30);
        mainHBox.setStyle("-fx-background-color: rgba(14,13,13,0.57); -fx-padding: 10px;");
        mainHBox.setAlignment(Pos.CENTER);

        mainHBox.getChildren().addAll(delete(),save(), open());
        return mainHBox;
    }

    public Button save(){
        Button saveB = new Button("Зберегти");
        saveB.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        saveB.setOnAction(actionEvent -> {
            fileIOManager =  new FileIOManager();
            fileIOManager.saveFile(grid, gridCanvas);
        });
        return saveB;
    }

    public Button open(){
        Button openB = new Button("Відкрити");
        openB.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        openB.setOnAction(actionEvent -> {
            fileIOManager =  new FileIOManager();
            fileIOManager.loadFile(grid, gridCanvas);
        });
        return openB;
    }

    public Button delete(){
        Button deleteB = new Button("Видалити");
        deleteB.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        deleteB.setOnAction(actionEvent -> {
            Stage delStage = new Stage();
            Scene delScene = new Scene(deleteWindow(delStage));
            delStage.setTitle("Видалити(очистити) полотно");
            delStage.setScene(delScene);
            delStage.initModality(Modality.APPLICATION_MODAL);
            delStage.show();
        });
        return deleteB;
    }

    private BorderPane deleteWindow(Stage stage){
        BorderPane box = new BorderPane();
        imageManager = new ImageManager();
        box.setBackground(new Background(imageManager.settingsBackground()));

        Label text = new Label("Ви впевнені, що хочете видалити(очистити) полотно?");
        text.setStyle("-fx-text-fill: black; -fx-font-size: 30px; -fx-padding: 10px;");

        Label textHint = new Label("Натисніть 'так' - для підтвердження або 'ні' - для скасування.");
        textHint.setStyle("-fx-text-fill: black; -fx-font-size: 20px; -fx-padding: 10px;");

        VBox textBox = new VBox(10);
        textBox.setAlignment(Pos.CENTER);
        textBox.getChildren().addAll(text, textHint);

        ButtonBar buttonBar = new ButtonBar();
        buttonBar.setPadding(new Insets(0, 20.0, 20.0, 0));
        Button yesButton = new Button("Так");
        yesButton.setStyle("-fx-font-size: 20px;");
        yesButton.setOnAction(actionEvent -> {
            grid.clearGrid();
            gridCanvas.paint();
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
