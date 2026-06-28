package org.example.reconocergestosjavafx.vercosas;

import org.opencv.core.*;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;
import org.opencv.highgui.HighGui;
import org.opencv.imgproc.Imgproc;

public class FacialExpressionRecognition {
    static {// Carga la librería nativa de OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }
    public void detectAndDisplay(Mat frame, CascadeClassifier faceCascade, CascadeClassifier eyesCascade) {
        Mat gray = new Mat();
        Imgproc.cvtColor(frame, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.equalizeHist(gray, gray);

        MatOfRect faces = new MatOfRect();
        faceCascade.detectMultiScale(gray, faces);

        for (Rect face : faces.toList()) {
            Point center = new Point(face.x + face.width / 2, face.y + face.height / 2);
            Imgproc.ellipse(frame, center, new Size(face.width / 2, face.height / 2), 0, 0, 360, new Scalar(255, 0, 255));

            Mat faceROI = gray.submat(face);
            MatOfRect eyes = new MatOfRect();
            eyesCascade.detectMultiScale(faceROI, eyes);

            for (Rect eye : eyes.toList()) {
                Point eyeCenter = new Point(face.x + eye.x + eye.width / 2, face.y + eye.y + eye.height / 2);
                int radius = (int) Math.round((eye.width + eye.height) * 0.25);
                Imgproc.circle(frame, eyeCenter, radius, new Scalar(255, 0, 0), 4);
            }
        }

        HighGui.imshow("Face Detection - Expression", frame);
    }

    public void run() {
        String faceCascadePath = "data/haarcascade_frontalface_default.xml";
        String eyesCascadePath = "data/haarcascade_eye.xml";
        CascadeClassifier faceCascade = new CascadeClassifier();
        CascadeClassifier eyesCascade = new CascadeClassifier();

        if (!faceCascade.load(faceCascadePath)) {
            System.err.println("Error loading face cascade.");
            return;
        }
        if (!eyesCascade.load(eyesCascadePath)) {
            System.err.println("Error loading eyes cascade.");
            return;
        }

        VideoCapture capture = new VideoCapture(0);
        if (!capture.isOpened()) {
            System.err.println("Error opening video capture.");
            return;
        }

        Mat frame = new Mat();
        while (capture.read(frame)) {
            if (frame.empty()) break;
            detectAndDisplay(frame, faceCascade, eyesCascade);
            if (HighGui.waitKey(10) == 27) break; // Press 'ESC' to exit
        }
        frame.release();
        capture.release();
    }

    public static void main(String[] args) {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        FacialExpressionRecognition faceExRec =new FacialExpressionRecognition();
        faceExRec.run();
    }
}
