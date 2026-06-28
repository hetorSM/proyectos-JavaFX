package org.example.controlmenu;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CreadorBoton {
    private double botonAncho;
    private double botonAlto;
    private String botonEstilo;
    private String rutaImagen;
    private double imagenAncho;
    private double imagenAlto;

    public CreadorBoton(String rutaImagen) {
        this.rutaImagen = rutaImagen;
        this.botonAncho = 50.0;
        this.botonAlto = 50.0;
        this.botonEstilo = "-fx-background-color: #00b6ff; " +
                "-fx-background-radius: 100; " +
                "-fx-border-radius: 100;";
        this.imagenAncho = 35.0;
        this.imagenAlto = 35.0;
    }

    public Button cargarBoton() {
        Button newButton = crearNuevoBoton();
        ImageView imageView = crearNuevoImagen();
        newButton.setGraphic(imageView);
        return newButton;
    }

    public Button crearNuevoBoton() {
        Button newButton = new Button();
        newButton.setPrefWidth(this.botonAncho);
        newButton.setPrefHeight(this.botonAlto);
        newButton.setStyle(this.botonEstilo);
        return newButton;
    }

    public ImageView crearNuevoImagen() {
        Image image = new Image(this.rutaImagen);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(this.imagenAncho);
        imageView.setFitHeight(this.imagenAlto);
        return imageView;
    }

}
