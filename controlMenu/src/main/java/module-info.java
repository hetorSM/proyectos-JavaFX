module org.example.controlmenu {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.controlmenu to javafx.fxml;
    exports org.example.controlmenu;
}