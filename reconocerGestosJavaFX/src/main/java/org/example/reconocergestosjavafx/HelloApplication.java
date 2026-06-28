package org.example.reconocergestosjavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

import org.opencv.core.Core;

import java.io.IOException;

public class HelloApplication extends Application {
    public static final String CORE_VERSION = "OpenCV cargado correctamente: " + Core.VERSION + "v";
    private static final String ventana[] = new String[]{
            "inicio-view", "todocam-view", "camara-view", "personas-view", "emocion-view"};
    private static final String ventanaTitulo[] = new String[]{"App de camara con detector de caras con libreria Core",
    "Detector de cara, cantidad y emociones","Ver la camra","Detector personas","Detector emocionoes"};
    private static Stage stage;
    private static CameraModuleV2 camera = new CameraModuleV2();

    static { // Carga la librería nativa de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        System.out.println(CORE_VERSION);
        camera.startNewPanelCamara();
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stageInicio) throws IOException {
        stage = stageInicio;
        /*
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("todocam-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 620, 540);
        stage.setTitle("Detección Camara");
        stage.setScene(scene);
        stage.show();*/
        volverPanelPrincipal(0, 0);
    }

    public static void close() {
        camera.closeCamera();
    }

    @Override
    public void stop() {
        HelloApplication.close();
    }

    public static void volverPanelPrincipal(int index, int titulo) {
        if (index < 0 || index >= ventana.length) index = 0;
        if (titulo < 0 || titulo >= ventanaTitulo.length) titulo = 0;
        try {
            Stage stage = HelloApplication.getStage();
            stage.close();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(ventana[index] + ".fxml"));
            Parent root = fxmlLoader.load();
            Stage stage2 = new Stage();
            HelloApplication.setStage(stage2);
            stage2.setTitle(ventanaTitulo[titulo]);
            stage2.setScene(new Scene(root));
            stage2.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void setStage(Stage stage) {
        HelloApplication.stage = stage;
    }

    public static Stage getStage() {
        return stage;
    }

    public static CameraModuleV2 getCamera() {
        return camera;
    }

    public static void setCamera(CameraModuleV2 camera) {
        HelloApplication.camera = camera;
    }
}
