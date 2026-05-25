package app.tutorial;

import app.base.ImageManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.text.TextAlignment;

public class TutorialScreen {
    private ImageManager imageManager;

    public BorderPane tutorialWindow(){
        BorderPane box = new BorderPane();
        box.setPrefWidth(500.0);
        imageManager = new ImageManager();
        box.setBackground(new Background(imageManager.settingsBackground()));

        Label title = new Label("Туторіал");
        title.setStyle(" -fx-font-size: 40px; -fx-text-fill: black; -fx-font-weight: bold;");

        VBox titleVBox = new VBox(title, new Separator());
        titleVBox.setAlignment(Pos.TOP_CENTER);
        titleVBox.setPadding(new Insets(20,0,0,0));
        box.setTop(titleVBox);

        Label mainText = new Label("Вітаю у програмі \"Піксельна Вишивка\"! Це туторіал(інструкція), який допоможе Вам зрозуміти механіку цієї програми.\n" +
                " \n" +
                "На Головній сторінці є три кнопки: \"Створити\", \"Туторіал\" та знак зубчастого колеса(налаштування).\n" +
                "\n" +
                "Натиснувши кнопку \"Створити\", Ви перейдете до Редактора, де Ви можете малювати на полотні будь-які орнаменти.\n" +
                "\n" +
                "Ліворуч буде панель з кольорами - \"Кольорова палітра\", де Ви можете обрати один з доступних кольорів або гумку, для стирання потрібних клітинок.\n" +
                "\n" +
                "Праворуч буде панель з додатковими інструментами - \"Симетрія\", де можна обрати горизонтальну і/або вертикальну симетрію, а також дублювання, щоб зробити копію вже намальованого орнаменту.\n" +
                "Звертаю Вашу увагу, що дублювання не буде працювати, поки Ви не оберете якусь симетрію!\n" +
                "\n" +
                "Знизу буде панель керування з кнопками: \"Видалити\", \"Зберегти\" та \"Відкрити\".\n" +
                "За допомогою кнопки \"Видалити\", у Вас очиститься полотно до початкового стану, зокрема і розмір полотна.\n" +
                "За допомогою кнопки \"Зберегти\", у Вас відкриється вікно, де Ви можете обрати, куди зберігти Ваш орнамент на Вашому комп'ютері у форматі .PNG.\n" +
                "За допомогою кнопки \"Відкрити\", у Вас відкриється вікно, де Ви можете обрати вже готові орнаменти у форматі .PNG, та продовжити їх редагування.\n" +
                "\n" +
                "Зверху буде те ж саме меню, що й на Головній сторінці, проте замість кнопки \"Створити\", буде кнопка \"Головна\", щоб повернутися до Головної (початкової) сторінки.\n" +
                "\n" +
                "Натиснувши кнопку \"Туторіал\",  перед Вами відкриється віконце з Туторіалом, де Ви можете ознайомитися з правилами та механікою програми.\n" +
                "Звертаю Вашу увагу, що основне вікно програми буде не доступне поки ви не закриєте вікно Туторіал!\n" +
                "\n" +
                "Натиснувши кнопку знак зубчастого колеса, перед Вами відкриється віконце Налаштувань, де Ви можете увімкни або вимкнути фонову музику, натиснувши на відповідну кнопку. \n" +
                "Звертаю Вашу увагу, що основне вікно програми буде не доступне поки ви не закриєте вікно Налаштувань.\n");
        mainText.setTextAlignment(TextAlignment.LEFT);
        mainText.setStyle(" -fx-font-size: 20px; -fx-text-fill: black; -fx-padding: 20px");
        mainText.setWrapText(true); //if on near the border => go to new line

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(mainText);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;"); //unvisible backgroung to see my img

        box.setCenter(scrollPane);
        return box;
    }
}
