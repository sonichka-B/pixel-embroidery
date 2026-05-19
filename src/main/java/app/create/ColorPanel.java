package app.create;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.Region;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ColorPanel {
    private final static double cell_Size = 30.0;
    private Rectangle currentCell = null;
    private Color currentColor = Color.BLACK;

    public Color getCurrentColor() {
        return currentColor;
    }

    public VBox addColorPanel(){
        VBox mainBox = new VBox(20);
        mainBox.setStyle("-fx-background-color: rgba(14,13,13,0.57); -fx-padding: 10px;");
        mainBox.setAlignment(Pos.CENTER);

        Label colorLabel = new Label("Кольорова палітра");
        colorLabel.setAlignment(Pos.CENTER);
        colorLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: white;");

        Button eraser = new Button("Гумка");
        eraser.setStyle("-fx-font-size: 30px;-fx-padding: 5px;");
        eraser.setOnAction(e -> {
            if(currentCell!= null){
                currentCell.setStroke(Color.DARKGRAY);
                currentCell.setStrokeWidth(1.0);
                currentCell = null;

                currentColor = Color.WHITE;
            }
        });

        mainBox.getChildren().addAll(colorLabel, new Separator(),colorsGrid(), new Separator(), eraser);
        return mainBox;
    }

    private TilePane colorsGrid(){
       TilePane grid = new TilePane();
       grid.setHgap(10.0);
       grid.setVgap(10.0);
       grid.setPrefColumns(6);
       grid.setPrefRows(2);
       grid.setMaxWidth(Region.USE_PREF_SIZE);
       grid.setPrefTileHeight(cell_Size);
       grid.setPrefTileWidth(cell_Size);

        Color[] colors = {Color.PINK, Color.RED, Color.ORANGE, Color.YELLOW,
                        Color.GREEN, Color.BLUE, Color.DARKBLUE, Color.MEDIUMPURPLE,
                        Color.LIGHTGRAY, Color.GRAY, Color.BLACK, Color.BROWN};

        for (Color color: colors){
            Rectangle cell = new Rectangle(cell_Size,cell_Size);
            cell.setFill(color);
            cell.setStroke(Color.DARKGRAY);
            cell.setStrokeWidth(1.0);

            cell.setOnMouseClicked(mouseEvent -> {
                if(currentCell!= null){
                    currentCell.setStroke(Color.DARKGRAY);
                    currentCell.setStrokeWidth(1.0);
                }
                cell.setStroke(Color.LIGHTBLUE);
                cell.setStrokeWidth(3.0);
                currentCell = cell;

                currentColor = color;
            });

            grid.getChildren().add(cell);
        }
       return grid;
    }
}
