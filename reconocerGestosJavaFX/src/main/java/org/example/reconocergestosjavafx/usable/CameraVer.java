package org.example.reconocergestosjavafx.usable;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.videoio.VideoCapture;

public class CameraVer {

    static { // Carga la librería nativa de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }

    private VideoCapture capture;

    public CameraVer() {
        this.capture = new VideoCapture();
    }

    /**
     * Abre la cámara especificada.
     *
     * @param cameraIndex El índice de la cámara (normalmente 0 para la cámara predeterminada).
     * @return true si la cámara se abrió correctamente, false en caso contrario.
     */
    public boolean openCamera(int cameraIndex) {
        if (capture.isOpened()) {
            System.out.println("La cámara ya está abierta.");
            return true;
        }
        boolean isOpened = capture.open(cameraIndex);
        if (!isOpened) {
            System.err.println("Error: No se pudo abrir la cámara con índice " + cameraIndex);
        }
        return isOpened;
    }

    /**
     * Cierra la cámara si está abierta.
     */
    public void closeCamera() {
        if (capture.isOpened()) {
            capture.release();
            System.out.println("Cámara cerrada.");
        } else {
            System.out.println("La cámara ya está cerrada.");
        }
    }

    /**
     * Captura cuadros de la cámara y los muestra en una ventana.
     * Presiona 'ESC' para salir del bucle de captura.
     */
    public void captureAndDisplay() {
        if (!capture.isOpened()) {
            System.err.println("Error: La cámara no está abierta.");
            return;
        }

        Mat frame = new Mat();
        System.out.println("Presiona 'ESC' para salir.");
        while (capture.read(frame)) {
            if (frame.empty()) {
                System.err.println("Error: No se capturó ningún cuadro.");
                break;
            }
            // Muestra el cuadro en una ventana
            HighGui.imshow("Camera Feed", frame);
            // Salir si se presiona 'ESC' (tecla 27 en ASCII)
            if (HighGui.waitKey(10) == 27) {
                break;
            }
        }
        frame.release();
        closeCamera(); // Cierra la cámara después de salir
    }

    public static void main(String[] args) {
        CameraVer camera = new CameraVer();
        if (camera.openCamera(0)) { // Intenta abrir la cámara con índice 0
            camera.captureAndDisplay();
        }
        HighGui.destroyAllWindows(); // Cierra todas las ventanas abiertas de HighGui
    }
}
