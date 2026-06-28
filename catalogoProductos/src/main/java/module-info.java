module org.example.catalogoproductos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.catalogoproductos to javafx.fxml;
    exports org.example.catalogoproductos;
}