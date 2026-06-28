package com.example.listadesplegableact4;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class ListaController {

    @FXML
    private ComboBox<String> mesComboBox;

    @FXML
    private Label selectedMesLabel;

    @FXML
    public void initialize() {
        mesComboBox.getItems().addAll(new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo",
                "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"});
    }

    @FXML
    void onComboBoxAction(ActionEvent event) {
        int index = mesComboBox.getSelectionModel().getSelectedIndex();
        String mesSeleccionado = mesComboBox.getSelectionModel().getSelectedItem();
        String resultado = "Indice: " + index + ", Mes: " + mesSeleccionado;
        selectedMesLabel.setText(resultado);
        System.out.println(resultado);
    }

}
