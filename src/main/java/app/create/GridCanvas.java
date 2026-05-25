package app.create;

import app.create.logic.DrawController;
import app.data.EmbroideryGrid;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GridCanvas extends Canvas {
    private final EmbroideryGrid grid;
    private double cellSize = 20.0;
    private final double originCellSize = 20.0;

    public GridCanvas(EmbroideryGrid grid) {
        this.grid = grid;
        setHeight(grid.getRows() * cellSize);
        setWidth(grid.getCols() * cellSize);
        paint();
    }
    public void paint(){
        GraphicsContext gc = getGraphicsContext2D();
        gc.clearRect(0, 0, getWidth(), getHeight());

        for (int x = 0; x < grid.getCols(); x++) {
            for (int y = 0; y < grid.getRows(); y++) {

                Color clr = grid.getPixel(x, y);
                gc.setFill(clr);
                gc.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(0.5);
                gc.strokeRect(x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }

    }
    public int getX(double mouseX){
        return (int) (mouseX / cellSize);
    }
    public int getY(double mouseY){
        return (int) (mouseY / cellSize);
    }

    public double getCellSize() {
        return cellSize;
    }

    public void setCellSize(double cellSize) {
        this.cellSize = cellSize;
        this.setHeight(grid.getRows() * cellSize);
        this.setWidth(grid.getCols() * cellSize);
    }
    public void goBackToOriginalSize(){
        setCellSize(originCellSize);
    }
}
