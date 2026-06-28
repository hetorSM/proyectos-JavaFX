module org.example.listatareastodolist {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;


    opens org.example.listatareastodolist to javafx.fxml;
    exports org.example.listatareastodolist;
}