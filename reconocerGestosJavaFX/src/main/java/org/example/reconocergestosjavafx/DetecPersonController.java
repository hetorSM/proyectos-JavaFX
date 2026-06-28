package org.example.reconocergestosjavafx;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class DetecPersonController {

    @FXML
    private Label contadorPersonas;

    @FXML
    private VBox containerCamara;

    @FXML
    private Label infoProgram;

    @FXML
    private Label textoCamara;
    private static ArrayList<Persona> personas;
    private static CameraModuleV2 camera;

    @FXML
    public void initialize() {
        camera = HelloApplication.getCamera();
        camera.setEmociones(false);
        camera.setTodo(false);
        camera.setNumeroPerson(true);
        containerCamara.getChildren().add(camera.getStackPane());
        //startCameraStream();
        personas = camera.getPersonas();
        infoProgram.setText(HelloApplication.CORE_VERSION);
        cargarTexto();
    }

    public void cargarTexto() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {// Actualiza la cantidad de personas detectadas
                contadorPersonas.setText(String.valueOf(personas.size()));
                mostrarPersonas();
            }
        };
        timer.start();
    }

    public void mostrarPersonas() {
        String textPerson = "";
        for (Persona persona : personas) {
            textPerson += persona.toString() + "\n";

        }
        textoCamara.setText(textPerson);
    }

    @FXML
    void volver(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(0, 0);
    }
}
