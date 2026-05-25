package app.data;

import javafx.scene.paint.Color;

public class EmbroideryGrid {
    private Color [][] grid;
    private int rows;
    private int cols;
    private final static int MAX= 30;
    private final static int MIN= 1;

    public EmbroideryGrid(int rows, int cols){
        if (rows>MAX || cols>MAX || rows<MIN || cols<MIN){
            throw new IllegalArgumentException("кількість клітинок не може бути більше" + MAX+ " або менше "+MIN+"!");
        }
        this.rows = rows;
        this.cols = cols;
        this.grid = new Color[rows][cols];
        clearGrid();
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public void setPixel(int x, int y, Color color){
        if(isValidCoordinate(x,y)){
            grid[x][y] = color;
        }
    }
    public Color getPixel(int x, int y){
        if(isValidCoordinate(x,y)){
            return grid[x][y];
        }
        return Color.WHITE;
    }
    private boolean isValidCoordinate(int x, int y){
        return x>=0 && x<cols && y>=0 && y<rows;
    }
    public void clearGrid(){
        for (int i =0; i<cols; i++){
            for (int j =0; j<rows; j++){
                grid[i][j] = Color.WHITE;
            }
        }
    }

    public void setNewGrid(Color[][] newGrid, int newCols, int newRows){
        this.grid = newGrid;
        this.cols = newCols;
        this.rows = newRows;
    }
}
