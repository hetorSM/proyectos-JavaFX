package org.example.proyectoinformet6p2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

public class InicioController {

    @FXML
    private TextField apellidosText;

    @FXML
    private CheckBox aprobado;

    @FXML
    private TextField nombreText;

    @FXML
    private TextField nomproyecText;

    @FXML
    private TextField notaText;

    @FXML
    void exportarHTML(ActionEvent event) {
        try {
            BaseData.exportarHTML();
        } catch (Exception e) {
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo al exportar el informe", "Error en exportar informe en HTML", e);
        }
    }

    @FXML
    void exportarPDF(ActionEvent event) {
        try {
            BaseData.exportarPDF();
        } catch (Exception e) {
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo al exportar el informe", "Error en exportar informe en  PDF", e);
        }
    }

    @FXML
    void guardar(ActionEvent event) {
        String nombre = nombreText.getText();
        String apellidos = apellidosText.getText();
        String nomproyec = nomproyecText.getText();
        double nota = 0;
        if (nombre.isEmpty() || apellidos.isEmpty() || nomproyec.isEmpty() || notaText.getText().isEmpty()) {
            Dialogos.alertaVentana("Alerta", "Dato vacio", "Uno o varios campos de texto estan vacios introduce datos");
            return;
        }
        try {
            nota = Double.parseDouble(notaText.getText());
        } catch (NumberFormatException e) {
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo numero incorrecto", "Error numero no correcto", e);
            return;
        }
        if (!BaseData.agregarAlumno(nombre, apellidos, nomproyec, nota)) return;
        Dialogos.textDialog("Informacion", "Informacion sobre el alumno agregado",
                "Los datos del alumno se han agregado correctamente", false);
        nombreText.setText("");
        apellidosText.setText("");
        nomproyecText.setText("");
        notaText.setText("");
    }

    @FXML
    void verInforme(ActionEvent event) {
        try {
            BaseData.generarInforme();
        } catch (Exception e) {
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo al generar el informe", "Error en generar informe", e);
        }
    }

}
