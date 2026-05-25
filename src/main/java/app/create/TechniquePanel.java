package app.create;

import app.create.logic.DrawController;
import app.create.logic.PatternProcessor;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class TechniquePanel {

    public VBox addTechniquePanel(PatternProcessor patternProcessor, GridCanvas canvas){
        VBox main = new VBox(20);
        main.setStyle("-fx-background-color: rgba(14,13,13,0.57); -fx-padding: 10px;");
        main.setAlignment(Pos.CENTER);

        Label symmetryLabel = new Label("Симетрія");
        symmetryLabel.setAlignment(Pos.CENTER);
        symmetryLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: white;");

        main.getChildren().addAll(symmetryLabel, new Separator(), horizontal(), vertical(), new Separator(), duplicate(patternProcessor, canvas));
        return main;
    }

    private CheckBox horizontal(){
        CheckBox horSym = new CheckBox("Горизонтальна");
        horSym.setStyle("-fx-font-size: 30px;-fx-padding: 5px;-fx-text-fill: white;");
        horSym.setOnAction(actionEvent -> {
            DrawController.horizontalSwitch = horSym.isSelected();
            DrawController.absoluteSymmetry = DrawController.horizontalSwitch && DrawController.verticalSwitch;
        });
        return horSym;
    }

    private CheckBox vertical(){
        CheckBox verSym = new CheckBox("Вертикальна");
        verSym.setStyle("-fx-font-size: 30px;-fx-padding: 5px;-fx-text-fill: white;");
        verSym.setOnAction(actionEvent -> {
            DrawController.verticalSwitch = verSym.isSelected();
            DrawController.absoluteSymmetry = DrawController.horizontalSwitch && DrawController.verticalSwitch;
        });
        return verSym;
    }

    private Button duplicate(PatternProcessor processor, GridCanvas canvas){
        Button copy = new Button("Дублювання");
        copy.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        copy.setOnAction(actionEvent -> {
            String duplicationDirection = "";
            DrawController.duplicateMode = true;
            if(DrawController.verticalSwitch && !DrawController.horizontalSwitch){
                duplicationDirection = "vertical";
            } else if(DrawController.horizontalSwitch && !DrawController.verticalSwitch){
                duplicationDirection = "horizontal";
            } else if(DrawController.verticalSwitch && DrawController.horizontalSwitch){
                duplicationDirection = "both";
            }
            if (!duplicationDirection.isEmpty()) {
                processor.duplicateFragment(duplicationDirection, canvas);
            } else {
                Alert warning = new Alert(Alert.AlertType.INFORMATION);
                warning.setTitle("Дублювання");
                warning.setHeaderText(null);
                warning.setContentText("Увімкніть хоча б одну вісь симетрії для дублювання.");
                warning.showAndWait();
            }
        });
        return copy;
    }
}
