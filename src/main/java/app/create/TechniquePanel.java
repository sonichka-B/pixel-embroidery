package app.create;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;

public class TechniquePanel {

    public VBox addTechniquePanel(){
        VBox main = new VBox(20);
        main.setStyle("-fx-background-color: rgba(14,13,13,0.57); -fx-padding: 10px;");
        main.setAlignment(Pos.CENTER);

        Label semetryLabel = new Label("Симетрія");
        semetryLabel.setAlignment(Pos.CENTER);
        semetryLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: white;");

        main.getChildren().addAll(semetryLabel, new Separator(), horizontal(), vertical(), new Separator(), duplicate());
        return main;
    }

    private Button horizontal(){
        Button horSem = new Button("Горизонтальна");
        horSem.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        horSem.setOnAction(actionEvent -> {

        });
        return horSem;
    }

    private Button vertical(){
        Button verSem = new Button("Вертикальна");
        verSem.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        verSem.setOnAction(actionEvent -> {

        });
        return verSem;
    }

    private Button duplicate(){
        Button copy = new Button("Дублювання");
        copy.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        copy.setOnAction(actionEvent -> {

        });
        return copy;
    }
}
