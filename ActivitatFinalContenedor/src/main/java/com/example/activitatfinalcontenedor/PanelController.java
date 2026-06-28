package com.example.activitatfinalcontenedor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.io.IOException;
import java.net.URL;
import javafx.scene.layout.Pane;

public class PanelController {

    @FXML
    private Button azulBoton;

    @FXML
    private Pane imagenContenedor;

    @FXML
    private Label mensageTexto;


    @FXML
    public void initialize() {
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        imagenContenedor.getStyleClass().add(HelloApplication.getContenedor().getTipoContenedor());
    }
    @FXML
    void volverPanelPrincipal(ActionEvent event) {
        try {
            Stage stage = HelloApplication.getStage();
            stage.close();
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("contenedor-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage2 = new Stage();
            HelloApplication.setStage(stage2);
            stage2.setTitle("Contenedores de basura");
            URL contenedor = getClass().getResource("icons8-trash-bin-64.png");
            stage2.getIcons().add(new ImageView(contenedor.toString()).getImage());
            stage2.setScene(new Scene(root));
            stage2.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
