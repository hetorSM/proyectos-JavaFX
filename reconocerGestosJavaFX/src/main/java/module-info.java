module org.example.reconocergestosjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires opencv;
    requires java.desktop;

    exports org.example.reconocergestosjavafx;
    exports org.example.reconocergestosjavafx.vercosas;
    opens org.example.reconocergestosjavafx.vercosas to javafx.fxml;

    opens org.example.reconocergestosjavafx.usable.app to javafx.graphics;
    exports org.example.reconocergestosjavafx.usable.app;
    opens org.example.reconocergestosjavafx to javafx.fxml, javafx.graphics;

}
