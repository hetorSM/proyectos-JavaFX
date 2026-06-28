package com.example.activitatfinalcontenedor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Map;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;


public class InfoController {

    @FXML
    private Button azulBoton;

    @FXML
    private ListView<String> lista;

    private ObservableList<String> usuariosData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        String material, contenedor;
        for (Map.Entry<String, String> entry : HelloApplication.getContenedor().getMaterialesContenedores().entrySet()) {
            material = entry.getKey();
            contenedor = entry.getValue();
            usuariosData.add("Material: " + material + " | Contenedor: " + contenedor);
        }
        lista.setItems(usuariosData);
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
