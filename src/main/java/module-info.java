module PixelEmbroidery {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.desktop;
    requires javafx.web;

    exports app.create;
    opens app.create to javafx.fxml, javafx.media;
    exports app.base;
    opens app.base to javafx.fxml, javafx.media;
    exports app.tutorial;
    opens app.tutorial to javafx.fxml, javafx.media;
    exports app.settings;
    opens app.settings to javafx.fxml, javafx.media;
    exports app.data;
    opens app.data to javafx.fxml, javafx.media;
    exports app.create.logic;
    opens app.create.logic to javafx.fxml, javafx.media;
}