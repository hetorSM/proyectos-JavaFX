package com.example.micalculadora;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculadoraController {
    private Operacion operacion = new Operacion();
    private String[] entradaOperacion = {"", "", ""};

    @FXML
    private TextField entradaTexto;

    @FXML
    void limpiar(ActionEvent event) {
        entradaTexto.setText("");
        operacion.limpiar();
        entradaOperacion = new String[]{"", "", ""};
    }

    @FXML
    void numeroMeter(ActionEvent event) {
        String numeroBoton = ((Button) event.getTarget()).getText();
        if (entradaOperacion[1].isEmpty()) {
            entradaOperacion[0] += numeroBoton;
            operacion.setOperadorA(Double.parseDouble(entradaOperacion[0]));
        } else {
            entradaOperacion[2] += numeroBoton;
            operacion.setOperadorB(Double.parseDouble(entradaOperacion[2]));
        }
        actualizarDisplay();
    }

    @FXML
    void operacion(ActionEvent event) {
        String tipoOperacion = ((Button) event.getTarget()).getText();
        if (entradaOperacion[0].isEmpty()) {
            entradaOperacion[0] = "0";
            operacion.setOperadorA(0.0);
        }
        entradaOperacion[1] = " " + tipoOperacion + " ";
        operacion.setTipoOperacion(tipoOperacion);
        actualizarDisplay();
    }

    @FXML
    void resultado(ActionEvent event) {
        if (entradaOperacion[1].isEmpty()) {
            entradaTexto.setText("Error. Ingrese el tipo de operacion");
        } else if (entradaOperacion[2].isEmpty()) {
            entradaTexto.setText("Error. Ingrese el segundo numero");
        } else {
            entradaTexto.setText(operacion.getOperadorA() + entradaOperacion[1]
                    + operacion.getOperadorB() + " = " + operacion.calcular());
        }
    }

    private void actualizarDisplay() {
        StringBuilder textoSalida = new StringBuilder();
        for (String parte : entradaOperacion) {
            textoSalida.append(parte);
        }
        entradaTexto.setText(textoSalida.toString());
    }
}
