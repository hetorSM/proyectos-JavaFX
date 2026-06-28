package org.example.reconocergestosjavafx;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.ArrayList;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.VBox;

public class TodoCamaraController {

    @FXML
    private Rectangle background;

    @FXML
    private Label contadorPersonas;

    @FXML
    private VBox containerCamara;

    @FXML
    private Label dominantEmotion;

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
        camera.setTodo(true);
        camera.setNumeroPerson(false);
        containerCamara.getChildren().add(camera.getStackPane());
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
                actualizaEstado();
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

    public void actualizaEstado() {
        String emotion = "";
        String[] emotionArr = new String[]{"Feliz", "Relajado", "Concentrado", "Neutral"};
        int[] emocionNum = new int[emotionArr.length];
        int totalEmocionNum = 0;
        for (Persona persona : personas) {
            for (int i = 0; i < emotionArr.length; i++) {
                if (persona.getEmocion().equals(emotionArr[i])) {
                    emocionNum[i]++;
                }
            }
        }
        for (int i = 0; i < emocionNum.length; i++) {
            if (emocionNum[i] >= totalEmocionNum) {
                totalEmocionNum = emocionNum[i];
                emotion = emotionArr[i];
            }
        }
        colorEmocion(emotion);
        dominantEmotion.setText(emotion + "\nNº: " + totalEmocionNum); // Actualiza la emoción dominante
    }

    public void colorEmocion(String emotion) {// Cambia el fondo basado en la emoción dominante
        switch (emotion) {
            case "Feliz":
                background.setFill(Color.LIGHTGREEN); // Fondo verde para felicidad
                break;
            case "Concentrado":
                background.setFill(Color.LIGHTBLUE); // Fondo azul para concentración
                break;
            case "Relajado":
                background.setFill(Color.LIGHTYELLOW); // Fondo amarillo para relajación
                break;
            default:
                background.setFill(Color.LIGHTGRAY); // Fondo gris para neutralidad
                break;
        }
    }

    @FXML
    void volver(ActionEvent event) {
        HelloApplication.volverPanelPrincipal(0, 0);
    }
}
