module com.example.tp1bis {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires javafx.graphics;

    opens com.example.tp1bis to javafx.fxml;
    exports com.example.tp1bis;
    exports Modeles;
    exports Vue;
}