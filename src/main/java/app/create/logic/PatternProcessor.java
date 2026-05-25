package app.create.logic;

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
    public void duplicateFragment(){

    }
}
