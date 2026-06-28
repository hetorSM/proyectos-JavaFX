package org.example.reconocergestosjavafx.usable.app;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.reconocergestosjavafx.CameraModuleV2;
import org.opencv.core.Core;
import org.opencv.core.Mat;

public class App extends Application {
    private CameraModuleV2 camera;
    private ImageView imageView;

    @Override
    public void start(Stage stage) {
        // Cargar la librería de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        camera = new CameraModuleV2();
        if (!camera.openCamera(0)) {
            System.err.println("Error: No se pudo abrir la cámara.");
            return;
        }

        imageView = new ImageView();
        imageView.setFitWidth(640);
        imageView.setFitHeight(480);
        imageView.setPreserveRatio(true);

        StackPane root = new StackPane(imageView);
        root.getChildren().add(new StackPane(imageView));
        Scene scene = new Scene(root, 640, 480);

        stage.setTitle("Detección de Emociones");
        stage.setScene(scene);
        stage.show();

        startCameraStream();
    }

    private void startCameraStream() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                Mat frame = camera.captureFrame();
                if (frame != null) {
                    // Procesar el fotograma si es necesario
                    Mat processedFrame = camera.processFrame(frame);

                    // Convertir el fotograma procesado a una imagen de JavaFX
                    imageView.setImage(camera.matToImage(processedFrame));
                }
            }
        };
        timer.start();
    }

    @Override
    public void stop() {
        camera.closeCamera();
    }

    public static void main(String[] args) {
        launch();
        System.exit(0);
    }
}
