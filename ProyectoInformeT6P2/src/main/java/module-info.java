module org.example.proyectoinformet6p2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jasperreports;


    opens org.example.proyectoinformet6p2 to javafx.fxml;
    exports org.example.proyectoinformet6p2;
}