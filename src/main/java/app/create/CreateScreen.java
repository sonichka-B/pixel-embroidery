package app.create;

import app.base.ImageManager;
import app.base.MenuPanel;
import app.base.SceneManager;
import app.create.logic.DrawController;
import app.create.logic.PatternProcessor;
import app.data.EmbroideryGrid;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;

public class CreateScreen {
    private MenuPanel menuPanel;
    private ControlPanel controlPanel;
    private ImageManager imageManager;
    private TechniquePanel techniquePanel;
    private ColorPanel colorPanel;
    private GridCanvas gridCanvas;
    private  EmbroideryGrid embroideryGrid;
    private static int DEFAULT_GRID_SIZE = 30;
    private SceneManager sceneManager;
    private PatternProcessor patternProcessor;

    public CreateScreen(SceneManager sceneManager){
        this.sceneManager = sceneManager;
    }

    public BorderPane createWindow(){
        BorderPane mainBox = new BorderPane();
        menuPanel=new MenuPanel(sceneManager);
        colorPanel = new ColorPanel();
        techniquePanel = new TechniquePanel();
        embroideryGrid = new EmbroideryGrid(DEFAULT_GRID_SIZE,DEFAULT_GRID_SIZE);
        gridCanvas = new GridCanvas(embroideryGrid);
        new DrawController(embroideryGrid, gridCanvas, colorPanel);
        controlPanel = new ControlPanel(embroideryGrid, gridCanvas);
        imageManager = new ImageManager();
        mainBox.setBackground(new Background(imageManager.createBackgroundImage()));
        patternProcessor = new PatternProcessor(embroideryGrid);

        mainBox.setTop(menuPanel.createToolBar());
        mainBox.setCenter(gridCanvas);
        mainBox.setBottom(controlPanel.addControlPanel());
        mainBox.setLeft(colorPanel.addColorPanel());
        mainBox.setRight(techniquePanel.addTechniquePanel(patternProcessor, gridCanvas));
        return mainBox;
    }
}
