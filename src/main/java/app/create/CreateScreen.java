package app.create;

import app.base.ImageManager;
import app.base.MenuPanel;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class CreateScreen {
//    private MenuPanel menuPanel;
    private ImageManager imageManager;
    private ColorPanel colorPanel;

    public BorderPane createWindow(){
        BorderPane mainBox = new BorderPane();
        //add toolbar on top
//        menuPanel=new MenuPanel();
//        mainBox.setTop(menuPanel.addToolBar());

        imageManager = new ImageManager();
        mainBox.setBackground(new Background(imageManager.createBackgroundImage()));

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

//        mainBox.setCenter();
//        mainBox.setBottom();
        mainBox.setLeft(colorPanel.addColorPanel());
//        mainBox.setRight();
        return mainBox;
    }
}
