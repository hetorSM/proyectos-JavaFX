package org.example.reconocergestosjavafx.usable;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

public class CameraEmocionesMas extends CameraModule  {

    @Override
    public Mat processFrame(Mat frame) {
        // Convertir a escala de grises
        Mat gray = new Mat();
        Imgproc.cvtColor(frame, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.equalizeHist(gray, gray);

        // Cargar clasificadores
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascades/haarcascade_frontalface_default.xml");
        CascadeClassifier eyesCascade = new CascadeClassifier("data/haarcascades/haarcascade_eye.xml");
        CascadeClassifier smileCascade = new CascadeClassifier("data/haarcascades/haarcascade_smile.xml");

        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces, 1.1, 3, 0, new Size(30, 30), new Size());

        for (Rect face : faces.toArray()) {
            // Dibujar rectángulo alrededor del rostro
            Imgproc.rectangle(frame, face, new Scalar(255, 0, 0), 2);

            // Dividir la región del rostro en subregiones (mitad superior para ojos, inferior para sonrisa)
            Rect upperFace = new Rect(face.x, face.y, face.width, face.height / 2);
            Rect lowerFace = new Rect(face.x, face.y + face.height / 2, face.width, face.height / 2);

            Mat faceROI = gray.submat(face);
            Mat upperFaceROI = gray.submat(upperFace);
            Mat lowerFaceROI = gray.submat(lowerFace);

            // Detectar ojos en la mitad superior
            MatOfRect eyes = new MatOfRect();
            eyesCascade.detectMultiScale(upperFaceROI, eyes, 1.1, 5, 0, new Size(15, 15), new Size());

            boolean eyesDetected = !eyes.empty();
            for (Rect eye : eyes.toArray()) {
                Point eyeCenter = new Point(upperFace.x + eye.x + eye.width / 2, upperFace.y + eye.y + eye.height / 2);
                int radius = (int) Math.round((eye.width + eye.height) * 0.25);
                Imgproc.circle(frame, eyeCenter, radius, new Scalar(255, 255, 0), 2); // Círculo azul para ojos
            }

            // Detectar sonrisa en la mitad inferior
            MatOfRect smiles = new MatOfRect();
            smileCascade.detectMultiScale(lowerFaceROI, smiles, 1.8, 20, 0, new Size(25, 25), new Size());

            boolean smileDetected = !smiles.empty();
            for (Rect smile : smiles.toArray()) {
                Point smileTopLeft = new Point(lowerFace.x + smile.x, lowerFace.y + smile.y);
                Point smileBottomRight = new Point(lowerFace.x + smile.x + smile.width, lowerFace.y + smile.y + smile.height);
                Imgproc.rectangle(frame, smileTopLeft, smileBottomRight, new Scalar(0, 255, 0), 2); // Rectángulo verde para sonrisa
            }

            // Regla de inferencia: prioridad de emociones
            String emotion;
            if (smileDetected && eyesDetected) {
                emotion = "Feliz";
            } else if (smileDetected) {
                emotion = "Relajado";
            } else if (eyesDetected) {
                emotion = "Concentrado";
            } else {
                emotion = "Neutral";
            }

            // Mostrar emoción detectada en el marco
            Imgproc.putText(frame, "Emocion: " + emotion, new Point(face.x, face.y - 10),
                    Imgproc.FONT_HERSHEY_SIMPLEX, 0.9, new Scalar(0, 255, 255), 2);
        }

        return frame;
    }


}
