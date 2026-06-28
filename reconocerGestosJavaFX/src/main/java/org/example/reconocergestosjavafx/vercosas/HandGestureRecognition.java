package org.example.reconocergestosjavafx.vercosas;

import org.opencv.core.*;
import org.opencv.features2d.Features2d;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;
import org.opencv.videoio.VideoCapture;
import org.opencv.features2d.FastFeatureDetector;

public class HandGestureRecognition {
    private VideoCapture capture = new VideoCapture(0);
    private Mat frame = new Mat();
    private Mat gray = new Mat();
    private Mat outputFrame = new Mat();
    private MatOfKeyPoint keypoints;

    public void detectHandGesture(Mat frame) {
        Imgproc.cvtColor(frame, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.GaussianBlur(gray, gray, new Size(5, 5), 0);

        // Detect corners or features using Shi-Tomasi or FAST algorithm
        keypoints = new MatOfKeyPoint();
        FastFeatureDetector detector = FastFeatureDetector.create();
        detector.detect(gray, keypoints);

        // Draw keypoints (for visualization)
        frame.copyTo(outputFrame);
        Features2d.drawKeypoints(frame, keypoints, outputFrame);

        // Show result
        HighGui.imshow("Hand Gesture Recognition", outputFrame);
    }

    public void run() {
        if (!capture.isOpened()) {
            System.err.println("Error: Unable to open camera.");
            return;
        }
        while (capture.read(frame)) {
            if (frame.empty()) break;
            detectHandGesture(frame);
            if (HighGui.waitKey(10) == 27) break;// Press 'ESC' to exit
        }
        close();
    }

    public void close() {
        capture.release();
        frame.release();
        gray.release();
        outputFrame.release();
        keypoints.release();
    }

    public static void main(String[] args) {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        HandGestureRecognition handG = new HandGestureRecognition();
        handG.run();
    }
}

