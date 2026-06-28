package com.example.activitatfinalcontenedor;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {
    private static Stage stage;
    private static Contenedor contenedor = new Contenedor();

    @Override
    public void start(Stage stage1) throws IOException {
        stage = stage1;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("contenedor-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Contenedores de basura");
        URL contenedor = getClass().getResource("icons8-trash-bin-64.png");
        stage.getIcons().add(new ImageView(contenedor.toString()).getImage());
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public static Contenedor getContenedor() {
        return contenedor;
    }

    public static void setContenedor(Contenedor contenedor1) {
        contenedor = contenedor1;
    }

    public static Stage getStage() {
        return stage;
    }

    public static void setStage(Stage stage1) {
        stage = stage1;
    }
}