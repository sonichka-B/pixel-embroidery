package app.create;

import app.base.ImageManager;
import app.data.EmbroideryGrid;
import app.data.FileIOManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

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
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Видалити(очистити) полотно");
            alert.setHeaderText("Ви впевнені, що хочете видалити(очистити) полотно?");
            alert.setContentText("Натисніть 'так' - для підтвердження або 'ні' - для скасування.");
            Optional<ButtonType> result = alert.showAndWait();
            if(result.isPresent() && result.get() == ButtonType.OK){
                grid.clearGrid();
                grid.goBackToOriginalGrid();
                gridCanvas.goBackToOriginalSize();
                gridCanvas.paint();
            }
        });
        return deleteB;
    }
}
