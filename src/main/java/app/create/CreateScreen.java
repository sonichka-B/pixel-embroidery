package app.create;

import app.base.ImageManager;
import app.base.MenuPanel;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class CreateScreen {
//    private MenuPanel menuPanel;
    private ImageManager imageManager;

    public BorderPane createWindow(){
        BorderPane mainBox = new BorderPane();
        //add toolbar on top
//        menuPanel=new MenuPanel();
//        mainBox.setTop(menuPanel.addToolBar());

        imageManager = new ImageManager();
        mainBox.setBackground(new Background(imageManager.createBackgroundImage()));

//        mainBox.setCenter();
//        mainBox.setBottom();
//        mainBox.setLeft();
//        mainBox.setRight();
        return mainBox;
    }
}
