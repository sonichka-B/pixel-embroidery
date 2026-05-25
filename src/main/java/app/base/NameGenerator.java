package app.base;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class NameGenerator {
    private final int cellSSize =10;

    private List<PixelData> loadOrnamentData(){
        List<PixelData> pixelData = new ArrayList<>();
        Image name = new Image(getClass().getResourceAsStream("/images/name-icon.png"));
        PixelReader reader = name.getPixelReader();

        for(int row =0; row<(int) name.getHeight()/cellSSize; row++){
            for(int col=0; col<(int)name.getWidth()/cellSSize; col++){
                int x = col*cellSSize + cellSSize/2;
                int y = row*cellSSize + cellSSize/2;
                if(x< name.getWidth() && y< name.getHeight()){
                    Color color = reader.getColor(x, y);

                    if(!color.equals(Color.WHITE) && color.getOpacity()>0){ //check if it is not a background or it is visible
                        pixelData.add(new PixelData(col,row,color));
                    }
                }
            }
        }
        return pixelData;
    }

    public record PixelData(int col, int row, Color color){ }

    public Canvas drawOrnament(){
        Canvas canvas = new Canvas(500,500);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        List<PixelData> pixelList = loadOrnamentData();
        int[] index = {0};
        KeyFrame frame = new KeyFrame(Duration.millis(5), actionEvent -> {
            if(index[0]< pixelList.size()){
                PixelData pixelData = pixelList.get(index[0]);
                gc.setFill(pixelData.color);
                gc.fillRect(pixelData.col* cellSSize, pixelData.row*cellSSize, cellSSize,cellSSize);
                index[0]++;
            }
        });
        Timeline timeline = new Timeline(frame);
        timeline.setCycleCount(pixelList.size());
        timeline.play();
        return canvas;
    }
}
