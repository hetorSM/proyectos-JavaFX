package org.example.reconocergestosjavafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InicioController {

    @FXML
    private Label infoProgram;

    @FXML
    public void initialize() {
        infoProgram.setText("Camara Activa " + HelloApplication.CORE_VERSION);
    }

    @FXML
    void camara(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(2, 2);
    }

    @FXML
    void emociones(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(4, 4);
    }

    @FXML
    void personas(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(3, 3);
    }

    @FXML
    void todo(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(1, 1);
    }

}
