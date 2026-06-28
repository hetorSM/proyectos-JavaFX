package org.example.gestionreservas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

/**
 * Controlador para la ventana de visualización de la reserva.
 * Se encarga de mostrar los datos registrados y proporcionar opciones de navegación y ayuda.
 *
 * @author Hector Santandreu Martinez
 * @version 1.0
 * @since 2025-02-17
 */
public class MostrarController {

    @FXML
    private TextArea mostrartexto;

    /**
     * Inicializa la ventana mostrando los datos de la reserva almacenados en la anterior ventana del formulario.
     * Este método se ejecuta automáticamente cuando la vista es cargada.
     */
    @FXML
    public void initialize() {
        mostrartexto.setText(AppReservas.getRegistro().toString());
    }
    /**
     * Muestra la ventana de ayuda.
     *
     * @param event Evento que activa la apertura de la sección de ayuda.
     */
    @FXML
    void ayuda(ActionEvent event) {
        AppReservas.verAyuda();
    }
    /**
     * Retorna a la ventana principal del formulario de reservas.
     *
     * @param event Evento que activa el retorno a la pantalla principal.
     */
    @FXML
    void volver(ActionEvent event) {
        AppReservas.volverPanelPrincipal(0, 0);
    }

}
