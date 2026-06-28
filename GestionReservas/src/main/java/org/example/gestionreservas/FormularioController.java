package org.example.gestionreservas;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.Optional;

/**
 * Controlador para el formulario de reservas.
 * Gestiona la interacción del usuario con la interfaz gráfica y valida los datos ingresados.
 *
 * @author Hector Santandreu Martinez
 * @version 1.0
 * @since 2025-02-17
 */
public class FormularioController {

    @FXML
    private ChoiceBox<String> adicionalesBox;

    @FXML
    private CheckBox checkjornada;

    @FXML
    private TextField correoText;

    @FXML
    private DatePicker dataTiempo;

    @FXML
    private ChoiceBox<String> eventoBox;

    @FXML
    private VBox institucional;

    @FXML
    private VBox jornada;

    @FXML
    private ChoiceBox<String> mesasinstitucionalBox;

    @FXML
    private TextField nombreText;

    @FXML
    private TextField numeroText;

    @FXML
    private TextField numeroinstitucionalText;

    @FXML
    private TextField numerojornadaText;

    /**
     * Inicializa la interfaz de usuario y configura los valores de las listas desplegables.
     */
    @FXML
    public void initialize() {
        jornada.setVisible(false);
        institucional.setVisible(false);
        eventoBox.setItems(FXCollections.observableArrayList("Reunión", "Jornada educativa", "Celebración institucional"));
        adicionalesBox.setItems(FXCollections.observableArrayList("Proyector multimedia", "Conexión a Internet", "Catering", "Ninguno"));
        mesasinstitucionalBox.setItems(FXCollections.observableArrayList("Mesas redondas", "Mesas rectangulares"));
        eventoBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> actualizarVisibilidadCampos(newVal));
    }

    /**
     * Actualiza la visibilidad de los campos según el tipo de evento seleccionado.
     *
     * @param tipoEvento Tipo de evento seleccionado en la lista desplegable.
     */
    private void actualizarVisibilidadCampos(String tipoEvento) {
        if (tipoEvento.equals("Jornada educativa")) {
            jornada.setVisible(true);
            institucional.setVisible(false);
        } else if (tipoEvento.equals("Celebración institucional")) {
            jornada.setVisible(false);
            institucional.setVisible(true);
        } else {
            jornada.setVisible(false);
            institucional.setVisible(false);
        }
    }

    /**
     * Muestra la ventana de ayuda.
     *
     * @param event Evento de acción que dispara la apertura de la ventana de ayuda.
     */
    @FXML
    void ayuda(ActionEvent event) {
        AppReservas.verAyuda();
    }

    /**
     * Recoge y valida los datos ingresados por el usuario en el formulario.
     * Si los datos son correctos, se genera un registro y se pasa a la siguiente ventana.
     */
    @FXML
    private void recogerDatos() {
        String nombre = nombreText.getText();
        String correo = correoText.getText();
        String fechaEvento = (dataTiempo.getValue() != null) ? dataTiempo.getValue().toString() : "";
        String tipoEvento = eventoBox.getValue();
        String numeroAsistentes = numeroText.getText();
        String servicioAdicional = (adicionalesBox.getValue() != null) ? adicionalesBox.getValue() : "No seleccionada";
        String detallesEspecificos = "Ninguno";

        if (fechaEvento.isEmpty()) {
            alertaVentana("Error de Validación", "Falta la fecha del evento es obligatorio", "Por favor, complete todos los campos requeridos.");
            return;
        }
        if (nombre.isEmpty() || correo.isEmpty()) {
            alertaVentana("Error de Validación", "Faltan datos obligatorios, el nombre o el correo", "Por favor, complete todos los campos requeridos.");
            return;
        }
        if (tipoEvento == null) {
            alertaVentana("Error de Validación", "Faltan datos obligatorios, el tipo de evento", "Por favor, complete todos los campos requeridos.");
            return;
        }
        if (numeroAsistentes.isEmpty() || !esNumeroValido(numeroAsistentes)) {
            alertaVentana("Error de Validación", "Número de Asistentes inválido", "Ingrese un número válido en 'Número de Asistentes'.");
            return;
        }

        if ("Jornada educativa".equals(tipoEvento)) {
            String numeroPonencias = numerojornadaText.getText().trim();

            if (!numeroPonencias.isEmpty() && !esNumeroValido(numeroPonencias)) {
                alertaVentana("Error de Entrada", "Número de Ponencias inválido", "Ingrese un número válido en 'Ponencias'.");
                return;
            }
            detallesEspecificos = "\n" + (checkjornada.isSelected() ? "Si" : "NO") + " se necesitarán aulas de apoyo adicionales\nEl número de ponencias o actividades previstas: " + (numeroPonencias.isEmpty() ? "No especificado" : numeroPonencias);
        } else if ("Celebración institucional".equals(tipoEvento)) {
            String tipoMesa = mesasinstitucionalBox.getValue();
            String personasPorMesa = numeroinstitucionalText.getText().trim();
            if (!personasPorMesa.isEmpty() && !esNumeroValido(personasPorMesa)) {
                alertaVentana("Error de Entrada", "Número de Personas por Mesa inválido",
                        "Ingrese un número válido en 'Personas por Mesa'.");
                return;
            }
            detallesEspecificos = "\nMesas: " + (tipoMesa != null ? tipoMesa : "No especificado") +
                    "\nPersonas por mesa: " + (personasPorMesa.isEmpty() ? "No especificado" : personasPorMesa);
        }
        Registro registro = new Registro();
        registro.setNombre(nombre);
        registro.setCorreo(correo);
        registro.setFechaEvento(fechaEvento);
        registro.setTipoEvento(tipoEvento);
        registro.setNumeroAsistentes(numeroAsistentes);
        registro.setServicioAdicional(servicioAdicional);
        registro.setDetallesEspecificos(detallesEspecificos);
        System.out.println(registro);
        if (verificarDatos("Reserva en el Instituto María Enríquez",
                "Reserva de la Sala Polivalente, confirme que los datos son correctos", registro.toString(), true
        )) {
            AppReservas.setRegistro(registro);
            AppReservas.volverPanelPrincipal(1, 1);
        }
    }

    /**
     * Valida si un texto ingresado es un número válido.
     *
     * @param texto Texto a evaluar.
     * @return true si el texto contiene solo dígitos, false en caso contrario.
     */
    private boolean esNumeroValido(String texto) {
        return texto.matches("\\d+");
    }

    /**
     * Muestra un cuadro de diálogo informativo con un mensaje personalizado.
     *
     * @param titulo    Título del cuadro de diálogo.
     * @param cabecera  Encabezado del mensaje.
     * @param texto     Cuerpo del mensaje.
     * @param usarCampo Indica si se debe mostrar un área de texto expandible.
     */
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

    /**
     * Muestra un cuadro de confirmación con la información ingresada por el usuario.
     *
     * @param titulo Título del cuadro de diálogo.
     * @param cabecera Encabezado del mensaje.
     * @param texto Cuerpo del mensaje con los datos ingresados.
     * @param usarCampo Indica si se debe mostrar un área de texto expandible.
     * @return true si el usuario confirma, false si cancela.
     */
    public static boolean verificarDatos(String titulo, String cabecera, String texto, boolean usarCampo) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        if (usarCampo) {
            Label label = new Label("Informacion sobre la reserva realizada:");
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
        }
        Optional<ButtonType> result = alert.showAndWait();
        if (result.get() == ButtonType.OK) {
            return true;
        } else {
            return false;
        }
    }
    /**
     * Muestra una ventana de alerta con un mensaje de advertencia.
     *
     * @param titulo Título del cuadro de diálogo.
     * @param cabecera Encabezado del mensaje.
     * @param texto Cuerpo del mensaje de advertencia.
     */
    public static void alertaVentana(String titulo, String cabecera, String texto) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        alert.setContentText(texto);
        alert.showAndWait();
    }
}
