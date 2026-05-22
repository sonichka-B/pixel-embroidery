package app.data;

import app.create.GridCanvas;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class FileIOManager {

    public void saveFile(EmbroideryGrid grid, GridCanvas canvas){
        int cellSize = 20;
        int imgWidth = grid.getCols()*cellSize;
        int imgHeight = grid.getRows() *cellSize;

        BufferedImage image = new BufferedImage(imgWidth, imgHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        for (int row = 0; row < grid.getRows(); row++) {
            for (int col = 0; col < grid.getCols(); col++) {
                int x = col * cellSize;
                int y = row * cellSize;
                //convert color to AWT to write rectangles to .png
                javafx.scene.paint.Color fxColor = grid.getPixel(col, row);
                Color cellColor = new Color((float)fxColor.getRed(), (float)fxColor.getGreen(), (float)fxColor.getBlue(), (float)fxColor.getOpacity());
                g2d.setColor(cellColor);
                g2d.fillRect(x, y, cellSize, cellSize);
                g2d.setColor(Color.BLACK);
                g2d.drawRect(x, y, cellSize, cellSize);
            }
        }
        g2d.dispose();

        Window window = canvas.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png"));
        File selectedFile = fileChooser.showSaveDialog(window);
        if(selectedFile != null){
            try {
                ImageIO.write(image, "png", selectedFile);
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    public void loadFile(EmbroideryGrid grid, GridCanvas canvas){
        Window window = canvas.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png"));
        File selectedFile = fileChooser.showOpenDialog(window);
        if(selectedFile != null){
            try{
                BufferedImage image = ImageIO.read(selectedFile);
                int cellSize = 20;

                for (int row = 0; row < grid.getRows(); row++) {
                    for (int col = 0; col < grid.getCols(); col++) {
                        int centerX = col*cellSize + cellSize/2;
                        int centerY = row*cellSize + cellSize/2;

                        if(centerX<image.getWidth() && centerY<image.getHeight()){
                            //reverse convert for colors
                            int c = image.getRGB(centerX, centerY);
                            java.awt.Color awtColor = new java.awt.Color(c, true);

                            javafx.scene.paint.Color fxColor = javafx.scene.paint.Color.rgb(
                                  awtColor.getRed(),
                                  awtColor.getGreen(),
                                  awtColor.getBlue(),
                                  awtColor.getAlpha() / 255.0  //for prozorist of image
                            );
                            grid.setPixel(col, row, fxColor);
                        }else{
                            grid.setPixel(col,row, javafx.scene.paint.Color.WHITE);
                        }
                    }
                }
                canvas.paint();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
