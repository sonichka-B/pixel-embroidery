package app.base;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class MainScreen {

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
