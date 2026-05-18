package app.base;

import javafx.scene.image.Image;
import javafx.scene.layout.*;

import java.io.InputStream;

public class ImageManager {

    public Image icon(){
        InputStream iconStream = getClass().getResourceAsStream("/images/icon.jpg");
        return new Image(iconStream);
    }
    public BackgroundImage backgroundImage(){
        InputStream backgroundStream = getClass().getResourceAsStream("/images/base-background.png");
        Image backgroundImage = new Image(backgroundStream);
        return new BackgroundImage(backgroundImage,
                BackgroundRepeat.NO_REPEAT,BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT, new BackgroundSize(1.0,1.0, true,true,true,true));
    }
    public BackgroundImage settingsBackground(){
        InputStream backgroundStream = getClass().getResourceAsStream("/images/settings-window.png");
        Image backgroundImage = new Image(backgroundStream);
        return new BackgroundImage(backgroundImage,
                BackgroundRepeat.NO_REPEAT,BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(1.0,1.0, true,true,false,false));
    }

    public BackgroundImage createBackgroundImage(){
        InputStream backgroundStream = getClass().getResourceAsStream("/images/create-bg.png");
        Image backgroundImage = new Image(backgroundStream);
        return new BackgroundImage(backgroundImage,
                BackgroundRepeat.NO_REPEAT,BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT, new BackgroundSize(1.0,1.0, true,true,true,true));
    }
}
