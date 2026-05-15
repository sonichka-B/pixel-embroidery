module PixelEmbroidery {
    requires javafx.controls;
    requires javafx.fxml;

//    opens app to javafx.fxml;
//    exports app;
    exports app.create;
    opens app.create to javafx.fxml;
    exports app.base;
    opens app.base to javafx.fxml;
    exports app.tutorial;
    opens app.tutorial to javafx.fxml;
    exports app.settings;
    opens app.settings to javafx.fxml;
    exports app.data;
    opens app.data to javafx.fxml;
    exports app.create.logic;
    opens app.create.logic to javafx.fxml;
}