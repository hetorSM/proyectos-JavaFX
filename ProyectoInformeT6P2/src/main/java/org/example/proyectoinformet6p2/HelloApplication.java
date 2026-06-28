package org.example.proyectoinformet6p2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static final String ventanaTitulo = "Crear un informe con JasperReports en una aplicación JavaFX en IntelliJ";
    private static Stage stage;

    @Override
    public void start(Stage stage1) throws IOException {
        setStage(stage1);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("inicio-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 850, 500);
        stage.setTitle(ventanaTitulo);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public static void setStage(Stage stage) {
        HelloApplication.stage = stage;
    }

    public static Stage getStage() {
        return stage;
    }

}