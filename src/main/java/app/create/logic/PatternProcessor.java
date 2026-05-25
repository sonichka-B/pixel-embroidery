package app.create.logic;

import app.create.GridCanvas;
import app.data.EmbroideryGrid;
import javafx.scene.paint.Color;

public class PatternProcessor {
    private final EmbroideryGrid grid;

    public PatternProcessor(EmbroideryGrid grid){
        this.grid = grid;
    }

    public void applyHorizontalSymmetry(int x, int y, Color color){
        int newX = grid.getCols()-1-x;
        grid.setPixel(newX, y, color);
    }
    public void applyVerticalSymmetry(int x, int y, Color color){
        int newY = grid.getRows() -1-y;
        grid.setPixel(x, newY, color);
    }
    public void applyAbsoluteSymmetry(int x, int y, Color color){
        int newX = grid.getCols()-1-x;
        int newY = grid.getRows() -1-y;
        grid.setPixel(newX, newY, color);
    }
    public void duplicateFragment(String direction, GridCanvas canvas){
        int oldCols = grid.getCols();
        int oldRows = grid.getRows();
        int newCols = oldCols;
        int newRows = oldRows;

        if (direction.equals("horizontal") || direction.equals("both")) newCols = oldCols * 2;

        if (direction.equals("vertical") || direction.equals("both")) newRows = oldRows * 2;

        Color[][] oldData = new Color[oldCols][oldRows];
        for (int x = 0; x < oldCols; x++) {
            for (int y = 0; y < oldRows; y++) {
                oldData[x][y] = grid.getPixel(x, y);
            }
        }
        Color[][] newData = new Color[newCols][newRows];

        for (int x = 0; x < newCols; x++) {
            for (int y = 0; y < newRows; y++) {
                newData[x][y] = oldData[x % oldCols][y % oldRows];  //use % to make duplicate
            }
        }
        grid.setNewGrid(newData, newCols, newRows);
        if (canvas.getCellSize() > 2) canvas.setCellSize(canvas.getCellSize() / 2); //make cell size smaller
        canvas.paint();
    }
}
