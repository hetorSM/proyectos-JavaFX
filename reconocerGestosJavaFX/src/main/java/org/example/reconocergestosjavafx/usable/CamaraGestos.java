package org.example.reconocergestosjavafx.usable;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;
public class CamaraGestos extends CameraModule {
    @Override
    public Mat processFrame(Mat frame) {
        // Convertir el cuadro a escala de grises
        Mat gray = new Mat();
        org.opencv.imgproc.Imgproc.cvtColor(frame, gray, org.opencv.imgproc.Imgproc.COLOR_BGR2GRAY);

        // Cargar el clasificador de rostros
        CascadeClassifier faceCascade = new CascadeClassifier("data/haarcascade_frontalface_default.xml");
        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces);

        for (Rect face : faces.toArray()) {
            // Suponiendo que tienes un detector de landmarks aquí
            // Pseudocódigo: List<Point> landmarks = detectLandmarks(face);

            // A continuación, podrías usar los puntos de landmarks para detectar gestos:
            // Por ejemplo, si detectas una sonrisa:
            // if (landmarks[48].y > landmarks[54].y) { // Sonrisa detectada
            //     Imgproc.putText(frame, "Sonrisa", new Point(face.x, face.y - 30),
            //                     Imgproc.FONT_HERSHEY_SIMPLEX, 1, new Scalar(0, 255, 0), 2);
            // }

            org.opencv.imgproc.Imgproc.rectangle(frame, face, new Scalar(0, 255, 0));
        }

        return frame;
    }

}
