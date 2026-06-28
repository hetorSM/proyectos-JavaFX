package org.example.reconocergestosjavafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class CamaraController {

    @FXML
    private VBox containerCamara;

    @FXML
    private Label infoProgram;
    private static CameraModuleV2 camera;

    @FXML
    public void initialize() {
        camera = HelloApplication.getCamera();
        camera.setEmociones(false);
        camera.setTodo(false);
        camera.setNumeroPerson(false);
        containerCamara.getChildren().add(camera.getStackPane());
        infoProgram.setText(HelloApplication.CORE_VERSION);
    }

    @FXML
    void volver(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(0, 0);
    }
}
