package com.example.activitatfinalcontenedor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class ContenedorController {

    @FXML
    private Button amarilloBoton;

    @FXML
    private Button azulBoton;

    @FXML
    private Button comprobarBoton;

    @FXML
    private Button grisBoton;

    @FXML
    private Button marronBoton;

    @FXML
    private Label mensageTexto;

    @FXML
    private Button verdeBoton;

    @FXML
    private TextField entradaTexto;

    @FXML
    private Button infoBoton;

    @FXML
    public void initialize() {
        URL actualizar = getClass().getResource("icons8-actualizar-32.png");
        URL contenedor = getClass().getResource("icons8-trash-bin-64.png");
        comprobarBoton.setGraphic(new ImageView(actualizar.toString()));
        amarilloBoton.setGraphic(new ImageView(contenedor.toString()));
        azulBoton.setGraphic(new ImageView(contenedor.toString()));
        grisBoton.setGraphic(new ImageView(contenedor.toString()));
        marronBoton.setGraphic(new ImageView(contenedor.toString()));
        verdeBoton.setGraphic(new ImageView(contenedor.toString()));
        mensageTexto.setText("Introducir el residuo para tirar");
    }

    public void volverPanel() {
        try {
            Stage stage = HelloApplication.getStage();
            stage.close();
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("panel-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage2 = new Stage();
            HelloApplication.setStage(stage2);
            stage2.setTitle("Contenedores de basura panel");
            URL contenedor = getClass().getResource("icons8-trash-bin-64.png");
            stage2.getIcons().add(new ImageView(contenedor.toString()).getImage());
            stage2.setScene(new Scene(root));
            stage2.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void contenedorAmarillo(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().comprobarMaterial(material, "Amarillo");
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        volverPanel();
    }

    @FXML
    void contenedorAzul(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().comprobarMaterial(material, "Azul");
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        volverPanel();
    }

    @FXML
    void contenedorGris(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().comprobarMaterial(material, "Gris");
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        volverPanel();
    }

    @FXML
    void contenedorMarron(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().comprobarMaterial(material, "Marron");
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        volverPanel();
    }

    @FXML
    void contenedorVerde(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().comprobarMaterial(material, "Verde");
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
        volverPanel();
    }

    @FXML
    void verificar(ActionEvent event) {
        String material = entradaTexto.getText().toLowerCase().trim();
        HelloApplication.getContenedor().verificar(material);
        mensageTexto.setText(HelloApplication.getContenedor().getContestacion());
    }

    @FXML
    void verInfo(ActionEvent event) {
        try {
            Stage stage = HelloApplication.getStage();
            stage.close();
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("info-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage2 = new Stage();
            HelloApplication.setStage(stage2);
            stage2.setTitle("Contenedores Informacion");
            URL contenedor = getClass().getResource("icons8-trash-bin-64.png");
            stage2.getIcons().add(new ImageView(contenedor.toString()).getImage());
            stage2.setScene(new Scene(root));
            stage2.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
