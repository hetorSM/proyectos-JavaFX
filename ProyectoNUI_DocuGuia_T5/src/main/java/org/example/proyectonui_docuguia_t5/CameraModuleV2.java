package org.example.proyectonui_docuguia_t5;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;

import java.util.ArrayList;

public class CameraModuleV2 {
    private VideoCapture capture;
    private ArrayList<Persona> personas; // Lista para almacenar personas detectadas
    private StackPane stackPane;
    private boolean numeroPerson = false, emociones = false, todo = false;

    public CameraModuleV2() {
        this.personas = new ArrayList<>();
    }

    public StackPane startNewPanelCamara() {
        if (!this.openCamera(0)) {
            System.err.println("Error: No se pudo abrir la cámara.");
            return null;
        }
        ImageView imageView = new ImageView();
        imageView.setFitWidth(640);
        imageView.setFitHeight(480);
        imageView.setPreserveRatio(true);
        startCameraStream(imageView);
        stackPane = new StackPane(imageView);
        return stackPane;
    }

    private void startCameraStream(ImageView imageView) {
        CameraModuleV2 camera = this;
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

    public boolean openCamera(int cameraIndex) {
        capture = new VideoCapture(cameraIndex);
        return capture.isOpened();
    }

    public Mat captureFrame() {
        if (capture == null || !capture.isOpened()) return null;
        Mat frame = new Mat();
        capture.read(frame);
        return frame;
    }

    public Image matToImage(Mat frame) {
        if (frame == null || frame.empty()) return null;

        int width = frame.cols();
        int height = frame.rows();
        int channels = frame.channels();
        WritableImage img = new WritableImage(width, height);
        PixelWriter pw = img.getPixelWriter();

        byte[] buffer = new byte[width * height * channels];
        frame.get(0, 0, buffer);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int index = (y * width + x) * channels;
                int b = buffer[index] & 0xFF;
                int g = (channels > 1) ? buffer[index + 1] & 0xFF : b;
                int r = (channels > 2) ? buffer[index + 2] & 0xFF : b;

                pw.setColor(x, y, Color.rgb(r, g, b));
            }
        }
        return img;
    }

    public void closeCamera() {
        if (capture != null) capture.release();
        System.exit(0);
    }

    public Mat processFrame(Mat frame) {
        // Convertir a escala de grises
        Mat gray = new Mat();
        Imgproc.cvtColor(frame, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.equalizeHist(gray, gray);

        // Cargar clasificadores
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascade_frontalface_default.xml");
        CascadeClassifier eyesCascade = new CascadeClassifier("data/haarcascade_eye.xml");
        CascadeClassifier smileCascade = new CascadeClassifier("data/haarcascade_smile.xml");

        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces, 1.1, 3, 0, new Size(30, 30), new Size());

        personas.clear(); // Limpiar lista de personas detectadas

        int id = 1; // Identificador único para cada persona
        for (Rect face : faces.toArray()) {
            // Dibujar rectángulo en el rostro
            Imgproc.rectangle(frame, face, new Scalar(0, 255, 0), 2);

            // Dividir la región del rostro en subregiones (mitad superior para ojos, inferior para sonrisa)
            Rect upperFace = new Rect(face.x, face.y, face.width, face.height / 2);
            Rect lowerFace = new Rect(face.x, face.y + face.height / 2, face.width, face.height / 2);

            Mat upperFaceROI = gray.submat(upperFace);
            Mat lowerFaceROI = gray.submat(lowerFace);

            // Detectar ojos
            MatOfRect eyes = new MatOfRect();
            eyesCascade.detectMultiScale(upperFaceROI, eyes, 1.1, 5, 0, new Size(15, 15), new Size());
            boolean eyesDetected = !eyes.empty();

            // Detectar sonrisa
            MatOfRect smiles = new MatOfRect();
            smileCascade.detectMultiScale(lowerFaceROI, smiles, 1.8, 20, 0, new Size(25, 25), new Size());
            boolean smileDetected = !smiles.empty();

            String emotion; // Determinar la emoción basada en las detecciones
            if (smileDetected && eyesDetected) emotion = "Feliz";
            else if (smileDetected) emotion = "Relajado";
            else if (eyesDetected) emotion = "Concentrado";
            else emotion = "Neutral";

            // Crear y almacenar la persona detectada
            personas.add(new Persona(id, emotion, face));

            // Mostrar el identificador y la emoción en el marco
            Point idPosition = new Point(face.x, face.y - 10);

            if (emociones) {
                Imgproc.putText(frame, emotion, idPosition,
                        Imgproc.FONT_HERSHEY_SIMPLEX, 0.6, new Scalar(255, 255, 255), 2);
            } else if (numeroPerson) {
                Imgproc.putText(frame, "Persona " + id, idPosition,
                        Imgproc.FONT_HERSHEY_SIMPLEX, 0.6, new Scalar(255, 255, 255), 2);
            } else if (todo) {
                Imgproc.putText(frame, "Persona " + id + " - " + emotion, idPosition,
                        Imgproc.FONT_HERSHEY_SIMPLEX, 0.6, new Scalar(255, 255, 255), 2);
            } else {
                Imgproc.putText(frame, "", idPosition,
                        Imgproc.FONT_HERSHEY_SIMPLEX, 0.6, new Scalar(255, 255, 255), 2);
            }
           /* Imgproc.putText(frame, "Persona " + id + " - " + emotion, idPosition,
                    Imgproc.FONT_HERSHEY_SIMPLEX, 0.6, new Scalar(255, 255, 255), 2);*/

            id++; // Incrementar identificador único
        }
        return frame;
    }

    public StackPane getStackPane() {
        return stackPane;
    }

    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    public boolean isTodo() {
        return todo;
    }

    public void setTodo(boolean todo) {
        this.todo = todo;
    }

    public boolean isEmociones() {
        return emociones;
    }

    public void setEmociones(boolean emociones) {
        this.emociones = emociones;
    }

    public boolean isNumeroPerson() {
        return numeroPerson;
    }

    public void setNumeroPerson(boolean numeroPerson) {
        this.numeroPerson = numeroPerson;
    }
}