module com.example.listadesplegableact4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.listadesplegableact4 to javafx.fxml;
    exports com.example.listadesplegableact4;
}