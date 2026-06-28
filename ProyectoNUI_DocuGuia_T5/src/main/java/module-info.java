module org.example.proyectonui_docuguia_t5 {
    requires javafx.controls;
    requires javafx.fxml;
    requires opencv;


    opens org.example.proyectonui_docuguia_t5 to javafx.fxml;
    exports org.example.proyectonui_docuguia_t5;
}