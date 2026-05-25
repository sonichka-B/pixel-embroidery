package app.create.logic;

import app.create.ColorPanel;
import app.create.GridCanvas;
import app.data.EmbroideryGrid;

public class DrawController {
    private final EmbroideryGrid embroideryGrid;
    private final GridCanvas gridCanvas;
    private final ColorPanel colorPanel;
    private final PatternProcessor patternProcessor;
    public static boolean horizontalSwitch;
    public static boolean verticalSwitch;
    public static boolean absoluteSymmetry = false;
    public static boolean duplicateMode = false;

    public DrawController(EmbroideryGrid embroideryGrid, GridCanvas gridCanvas, ColorPanel colorPanel) {
        DrawController.horizontalSwitch = false;
        DrawController.verticalSwitch = false;
        DrawController.absoluteSymmetry = false;
        DrawController.duplicateMode = false;

        this.embroideryGrid = embroideryGrid;
        this.gridCanvas = gridCanvas;
        this.colorPanel = colorPanel;
        this.patternProcessor = new PatternProcessor(embroideryGrid);

        setupMouse();
    }
    public void setupMouse(){
        gridCanvas.setOnMouseClicked(mouseEvent -> {
            drawProcessor(mouseEvent.getX(), mouseEvent.getY());});

        gridCanvas.setOnMouseDragged(mouseEvent -> {
            double mouseX = mouseEvent.getX();
            double mouseY = mouseEvent.getY();

            if (mouseX >= 0 && mouseX < gridCanvas.getWidth() &&
                    mouseY >= 0 && mouseY < gridCanvas.getHeight()) {
                drawProcessor(mouseX, mouseY);
            }});
    }

    public void drawProcessor(double mouseX, double mouseY){
        int x = gridCanvas.getX(mouseX);
        int y = gridCanvas.getY(mouseY);

        embroideryGrid.setPixel(x, y,colorPanel.getCurrentColor());

        if (absoluteSymmetry) {
            patternProcessor.applyAbsoluteSymmetry(x, y, colorPanel.getCurrentColor());
            patternProcessor.applyHorizontalSymmetry(x, y, colorPanel.getCurrentColor());
            patternProcessor.applyVerticalSymmetry(x, y, colorPanel.getCurrentColor());

        }else if(horizontalSwitch)
            patternProcessor.applyHorizontalSymmetry(x,y,colorPanel.getCurrentColor());
        else if(verticalSwitch)
            patternProcessor.applyVerticalSymmetry(x, y, colorPanel.getCurrentColor());


        gridCanvas.paint();
    }
}
