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

        Label symmetryLabel = new Label("Симетрія");
        symmetryLabel.setAlignment(Pos.CENTER);
        symmetryLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: white;");

        main.getChildren().addAll(symmetryLabel, new Separator(), horizontal(), vertical(), new Separator(), duplicate());
        return main;
    }
//checkbox instead of button
    private Button horizontal(){
        Button horSym = new Button("Горизонтальна");
        horSym.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        horSym.setOnAction(actionEvent -> {

        });
        return horSym;
    }

    private Button vertical(){
        Button verSym = new Button("Вертикальна");
        verSym.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        verSym.setOnAction(actionEvent -> {

        });
        return verSym;
    }

    private Button duplicate(){
        Button copy = new Button("Дублювання");
        copy.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        copy.setOnAction(actionEvent -> {

        });
        return copy;
    }
}
