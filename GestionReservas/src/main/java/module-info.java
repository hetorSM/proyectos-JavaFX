module org.example.gestionreservas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires javahelp;

    opens org.example.gestionreservas to javafx.fxml;
    exports org.example.gestionreservas;
}