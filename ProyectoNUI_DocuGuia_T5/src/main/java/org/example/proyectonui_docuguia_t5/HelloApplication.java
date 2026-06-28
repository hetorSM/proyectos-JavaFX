package org.example.proyectonui_docuguia_t5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.opencv.core.Core;

import java.io.IOException;

public class HelloApplication extends Application {
    public static final CameraModuleV2 camara = new CameraModuleV2();// Creamos la camara

    static { // Carga la librería nativa de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        System.out.println("OpenCV cargado correctamente: " + Core.VERSION + "v");
        camara.startNewPanelCamara();// Iniciamos la camara
        camara.setTodo(true);
    }

    @Override
    public void start(Stage stage) throws IOException {
        // La añadimos a nuestro panel
        StackPane myPanelCamara = camara.getStackPane();
        Scene scene = new Scene(myPanelCamara, 640, 480);
        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        //Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Mi camara panel!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}