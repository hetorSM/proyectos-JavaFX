module com.example.micalculadora {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.micalculadora to javafx.fxml;
    exports com.example.micalculadora;
}