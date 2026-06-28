package org.example.proyectoinformet6p2;

import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;

public class Dialogos {

    public static File seleccionarArchivo(Stage stage, String titulo, String extension, boolean esGuardar) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(titulo);
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Archivos " + extension.toUpperCase(), "*." + extension);
        fileChooser.getExtensionFilters().add(extFilter);
        return esGuardar ? fileChooser.showSaveDialog(stage) : fileChooser.showOpenDialog(stage);
    }


    public static void errorDialog(String titulo, String cabecera, String texto, Exception ex) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        alert.setContentText(texto);
        if (ex != null) {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            ex.printStackTrace(pw);
            String exceptionText = sw.toString();
            Label label = new Label("The exception stacktrace was:");
            TextArea textArea = new TextArea(exceptionText);
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxWidth(Double.MAX_VALUE);
            textArea.setMaxHeight(Double.MAX_VALUE);
            GridPane.setVgrow(textArea, Priority.ALWAYS);
            GridPane.setHgrow(textArea, Priority.ALWAYS);
            GridPane expContent = new GridPane();
            expContent.setMaxWidth(Double.MAX_VALUE);
            expContent.add(label, 0, 0);
            expContent.add(textArea, 0, 1);
            alert.getDialogPane().setExpandableContent(expContent);
        }
        alert.showAndWait();
    }

    public static void textDialog(String titulo, String cabecera, String texto, boolean usarCampo) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        if (usarCampo) {
            Label label = new Label("Informacion sobre la accion realizada:");
            TextArea textArea = new TextArea(texto);
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxWidth(Double.MAX_VALUE);
            textArea.setMaxHeight(Double.MAX_VALUE);
            GridPane.setVgrow(textArea, Priority.ALWAYS);
            GridPane.setHgrow(textArea, Priority.ALWAYS);
            GridPane expContent = new GridPane();
            expContent.setMaxWidth(Double.MAX_VALUE);
            expContent.add(label, 0, 0);
            expContent.add(textArea, 0, 1);
            alert.getDialogPane().setExpandableContent(expContent);
        } else {
            alert.setContentText(texto);
        }
        alert.showAndWait();
    }

    public static void alertaVentana(String titulo, String cabecera, String texto) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        alert.setContentText(texto);
        alert.showAndWait();
    }
}
