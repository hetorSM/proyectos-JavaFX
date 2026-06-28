package org.example.listatareastodolist;

import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Dialogos {
    private static final String TEXTOS_NUEVA[] = new String[]{"Nueva Tarea",
            "Introduce la nueva tarea en el campo de texto", "Introduce la tarea:"
    };
    private static final String TEXTOS_EDITAR[] = new String[]{"Editar Tarea",
            "Edite el estado de la tarea seleccionada", "Selecciona su estado:", "Editar Tarea",
            "Editar la tarea para modificar su contenido", "Introduce los cambios de la tarea:", "Informacion",
            "La tarea seleccionada fue modificada", "La tarea se ha editado con exito con los datos nuevos obtenidos"
    };
    private static final String TEXTOS_ALERTA[] = new String[]{"Alerta tarea nula",
            "Alerta la tarea esta vacia", "Tienes que introducir texto para que no este vacia"
    };
    private static final String TEXTOS_CONFIRMAR[] = new String[]{"Confirmacion Eliminar",
            "Confirmacion de la eliminacion de una tarea", "¿Estas seguro de eliminar esta tarea seleccionada de la lista?"
    };

    public static Tarea nuevaTarea() {
        TextInputDialog dialog = new TextInputDialog();
        Stage stage = (Stage) dialog.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
        dialog.setTitle(TEXTOS_NUEVA[0]);
        dialog.setHeaderText(TEXTOS_NUEVA[1]);
        dialog.setContentText(TEXTOS_NUEVA[2]);
        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            if (!result.get().equals("") && result.get() != null) {
                return new Tarea(Estado.PENDIENTE.toString(), result.get());
            } else {
                alertaVentana(TEXTOS_ALERTA[0], TEXTOS_ALERTA[1], TEXTOS_ALERTA[2]);
                return null;
            }
        }
        return null;
    }

    public static File seleccionarArchivo(Stage stage, String titulo, String extension, boolean esGuardar) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(titulo);
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Archivos " + extension.toUpperCase(), "*." + extension);
        fileChooser.getExtensionFilters().add(extFilter);
        return esGuardar ? fileChooser.showSaveDialog(stage) : fileChooser.showOpenDialog(stage);
    }


    public static void errorDialog(String titulo, String cabecera, String texto, Exception ex) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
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
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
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

    public static void editarTarea(Tarea tarea) {
        boolean editar = false;
        ArrayList<Estado> choices = new ArrayList<>(List.of(Estado.values()));
        choices.remove(Estado.TODO);
        ChoiceDialog<Estado> dialog = new ChoiceDialog<>(Estado.valueOf(tarea.getEstado().toUpperCase()), choices);
        Stage stage = (Stage) dialog.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
        dialog.setTitle(TEXTOS_EDITAR[0]);
        dialog.setHeaderText(TEXTOS_EDITAR[1]);
        dialog.setContentText(TEXTOS_EDITAR[2]);
        Optional<Estado> result1 = dialog.showAndWait();
        if (result1.isPresent()) {
            tarea.setEstado(result1.get().toString());
            editar = true;
        }
        TextInputDialog dialog2 = new TextInputDialog(tarea.getTareaTexto());
        Stage stage2 = (Stage) dialog2.getDialogPane().getScene().getWindow();
        stage2.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
        dialog2.setTitle(TEXTOS_EDITAR[3]);
        dialog2.setHeaderText(TEXTOS_EDITAR[4]);
        dialog2.setContentText(TEXTOS_EDITAR[5]);
        Optional<String> result2 = dialog2.showAndWait();
        if (result2.isPresent()) {
            if (!result2.get().equals("") && result2.get() != null) {
                tarea.setTareaTexto(result2.get());
                editar = true;
            } else {
                alertaVentana(TEXTOS_ALERTA[0], TEXTOS_ALERTA[1], TEXTOS_ALERTA[2]);
            }
        }
        if (editar) {
            textDialog(TEXTOS_EDITAR[6], TEXTOS_EDITAR[7], TEXTOS_EDITAR[8],false);
        }
    }

    public static void alertaVentana(String titulo, String cabecera, String texto) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        alert.setContentText(texto);
        alert.showAndWait();
    }

    public static boolean confirmacion() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Dialogos.class.getResource("planificacion.png").toString()));
        alert.setTitle(TEXTOS_CONFIRMAR[0]);
        alert.setHeaderText(TEXTOS_CONFIRMAR[1]);
        alert.setContentText(TEXTOS_CONFIRMAR[2]);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.get() == ButtonType.OK) {
            return true;
        } else {
            return false;
        }
    }

}
