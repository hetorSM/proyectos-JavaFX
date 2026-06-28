package org.example.reconocergestosjavafx.usable;

import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

public class CameraEmociones extends CameraModule {
    @Override
        public Mat processFrame(Mat frame) {
        // Convertir la imagen a escala de grises
        Mat gray = new Mat();
        Imgproc.cvtColor(frame, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.equalizeHist(gray, gray);

        // Cargar clasificadores
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascades/haarcascade_frontalface_default.xml");
        CascadeClassifier eyesCascade = new CascadeClassifier("data/haarcascades/haarcascade_eye.xml");
        CascadeClassifier smileCascade = new CascadeClassifier("data/haarcascades/haarcascade_smile.xml");

        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces);

        for (Rect face : faces.toArray()) {
            // Dibujar rectángulo en el rostro detectado
            Imgproc.rectangle(frame, face, new Scalar(255, 0, 0), 2);

            // Región de interés (ROI) del rostro detectado
            Mat faceROI = gray.submat(face);

            // Detectar ojos
            MatOfRect eyes = new MatOfRect();
            eyesCascade.detectMultiScale(faceROI, eyes);

            boolean eyesDetected = !eyes.empty();

            for (Rect eye : eyes.toArray()) {
                Point eyeCenter = new Point(face.x + eye.x + eye.width / 2, face.y + eye.y + eye.height / 2);
                int radius = (int) Math.round((eye.width + eye.height) * 0.25);
                Imgproc.circle(frame, eyeCenter, radius, new Scalar(255, 255, 0), 2); // Círculo azul para ojos
            }

            // Detectar sonrisa
            MatOfRect smiles = new MatOfRect();
            smileCascade.detectMultiScale(faceROI, smiles, 1.7, 20);

            boolean smileDetected = !smiles.empty();

            for (Rect smile : smiles.toArray()) {
                Point smileTopLeft = new Point(face.x + smile.x, face.y + smile.y);
                Point smileBottomRight = new Point(face.x + smile.x + smile.width, face.y + smile.y + smile.height);
                Imgproc.rectangle(frame, smileTopLeft, smileBottomRight, new Scalar(0, 255, 0), 2); // Rectángulo verde para sonrisa
            }

            // Inferir emociones
            String emotion;
            if (smileDetected && eyesDetected) emotion = "Feliz";
            if (eyesDetected) {
                if (!smileDetected) emotion = "Fruncido";
                else emotion = "Sorprendido";
            } else emotion = "Neutral";


            // Mostrar emoción detectada en el marco
            Imgproc.putText(frame, "Emocion: " + emotion, new Point(face.x, face.y - 10),
                    Imgproc.FONT_HERSHEY_SIMPLEX, 0.9, new Scalar(0, 255, 255), 2);
        }

        return frame;
    }
}