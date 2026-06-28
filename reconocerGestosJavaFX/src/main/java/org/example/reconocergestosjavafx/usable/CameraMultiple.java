package org.example.reconocergestosjavafx.usable;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;

public class CameraMultiple extends CameraModule {

    @Override
    public Mat processFrame(Mat frame) {
        // Convertir a escala de grises
        Mat gray = new Mat();
        org.opencv.imgproc.Imgproc.cvtColor(frame, gray, org.opencv.imgproc.Imgproc.COLOR_BGR2GRAY);

        // Cargar el clasificador de rostros
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascade_frontalface_default.xml");
        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces);

        // Dibujar rectángulos y asignar un identificador único
        int id = 1; // Identificador de cada rostro
        for (Rect face : faces.toArray()) {
            org.opencv.imgproc.Imgproc.rectangle(frame, face, new Scalar(0, 255, 0));
            Point idPosition = new Point(face.x, face.y - 10); // Ubicación del identificador
            org.opencv.imgproc.Imgproc.putText(
                    frame,
                    "Persona " + id,
                    idPosition,
                    org.opencv.imgproc.Imgproc.FONT_HERSHEY_SIMPLEX,
                    0.6,
                    new Scalar(255, 255, 255),
                    2
            );
            id++;
        }

        return frame;
    }

}
