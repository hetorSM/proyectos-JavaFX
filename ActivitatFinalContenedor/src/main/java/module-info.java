module com.example.activitatfinalcontenedor {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens com.example.activitatfinalcontenedor to javafx.fxml;
    exports com.example.activitatfinalcontenedor;
}