package app.create;

import app.base.ImageManager;
import app.base.MenuPanel;
import app.create.logic.DrawController;
import app.data.EmbroideryGrid;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class CreateScreen {
//    private MenuPanel menuPanel;
    private ImageManager imageManager;
    private TechniquePanel techniquePanel;
    private ColorPanel colorPanel;
    private GridCanvas gridCanvas;
    private  EmbroideryGrid embroideryGrid;
    private static int DEFAULT_GRID_SIZE = 30;

    public BorderPane createWindow(){
        BorderPane mainBox = new BorderPane();
        //add toolbar on top
//        menuPanel=new MenuPanel();
//        mainBox.setTop(menuPanel.addToolBar());

        imageManager = new ImageManager();
        mainBox.setBackground(new Background(imageManager.createBackgroundImage()));

        embroideryGrid = new EmbroideryGrid(DEFAULT_GRID_SIZE,DEFAULT_GRID_SIZE);
        gridCanvas = new GridCanvas(embroideryGrid);

        colorPanel = new ColorPanel();
//        ToggleButton hideColorPanel = new ToggleButton("Сховати палітру");
//        hideColorPanel.setOnAction(actionEvent -> {
//            if(hideColorPanel.isSelected()){
//                hideColorPanel.setText("Показати палітру");
//                colorPanel.addColorPanel().setVisible(false);
//                colorPanel.addColorPanel().setManaged(false);
//            }else{
//                hideColorPanel.setText("Сховати палітру");
//                colorPanel.addColorPanel().setVisible(true);
//                colorPanel.addColorPanel().setManaged(true);
//            }
//        });
        techniquePanel = new TechniquePanel();

        mainBox.setCenter(gridCanvas);
//        mainBox.setBottom();
        mainBox.setLeft(colorPanel.addColorPanel());
        mainBox.setRight(techniquePanel.addTechniquePanel());

        new DrawController(embroideryGrid, gridCanvas, colorPanel);
        return mainBox;
    }
}
