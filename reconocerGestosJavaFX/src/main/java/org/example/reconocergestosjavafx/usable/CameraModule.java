package org.example.reconocergestosjavafx.usable;

import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;

public class CameraModule {
    private VideoCapture capture;

    public boolean openCamera(int cameraIndex) {
        capture = new VideoCapture(cameraIndex);
        return capture.isOpened();
    }

    public void captureAndDisplay() {
        if (capture == null || !capture.isOpened()) {
            System.err.println("Error: La cámara no está abierta.");
            return;
        }

        Mat frame = new Mat();
        while (capture.read(frame)) {
            if (frame.empty()) break;

            // Llama a tu metodo de procesamiento aquí
            Mat processedFrame = processFrame(frame);

            // Muestra el fotograma procesado
            HighGui.imshow("Camera Feed", processedFrame);

            if (HighGui.waitKey(10) == 27) break; // Salir si se presiona 'ESC' (tecla 27 en ASCII)
        }

        frame.release();
        closeCamera();
    }

    public Mat processFrame(Mat frame) {
        // Convertir a escala de grises
        Mat gray = new Mat();
        org.opencv.imgproc.Imgproc.cvtColor(frame, gray, org.opencv.imgproc.Imgproc.COLOR_BGR2GRAY);

        // Cargar el clasificador
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascade_frontalface_default.xml");
        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces);

        // Dibujar rectángulos alrededor de las caras detectadas
        for (Rect face : faces.toArray()) {
            org.opencv.imgproc.Imgproc.rectangle(frame, face, new Scalar(0, 255, 0));
        }

        return frame;
    }


    public void closeCamera() {
        if (capture != null) {
            capture.release();
        }
    }
}