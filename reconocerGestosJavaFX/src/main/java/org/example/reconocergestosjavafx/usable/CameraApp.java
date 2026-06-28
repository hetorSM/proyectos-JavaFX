package org.example.reconocergestosjavafx.usable;

import org.opencv.core.Core;

public class CameraApp {
    public static void main(String[] args) {
        // Cargar la librería nativa de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        // Crear una instancia de CameraModule
        //CameraModule camera = new CameraModule();
       // CameraMultiple camera = new CameraMultiple();
        //CameraSonrisas camera = new CameraSonrisas();
        //CameraGestosBasicos camera = new CameraGestosBasicos();
        //CameraEmociones camera = new CameraEmociones();
        CameraEmocionesMas camera = new CameraEmocionesMas();
        // Abrir la cámara (índice 0 por defecto)
        if (!camera.openCamera(0)) {
            System.err.println("Error: No se pudo abrir la cámara.");
            return;
        }

        // Capturar y mostrar el video con procesamiento
        camera.captureAndDisplay();

        // Cerrar la cámara al final
        camera.closeCamera();

    }
}
