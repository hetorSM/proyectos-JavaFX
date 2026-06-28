package org.example.listatareastodolist;

import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.File;

import java.util.ArrayList;
import java.util.Collections;

public class ListaTareasController {

    @FXML
    private ComboBox<Estado> boxFiltro;

    @FXML
    private TableColumn<Tarea, String> colEstado;

    @FXML
    private TableColumn<Tarea, String> colTarea;

    @FXML
    private TableView<Tarea> tablaList;

    ObservableList<Tarea> tareasArrayListado = FXCollections.observableArrayList();
    ObservableList<Tarea> tareasListComp = FXCollections.observableArrayList();
    ObservableList<Tarea> tareasListPend = FXCollections.observableArrayList();
    ObservableList<Estado> opciones = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTarea.setCellValueFactory(new PropertyValueFactory<>("tareaTexto"));

        opciones.addAll(Estado.values());
        boxFiltro.setItems(opciones);
        boxFiltro.setValue(Estado.TODO);
        tablaList.setItems(tareasArrayListado);
        boxFiltro.setOnAction(event -> {
            rellenarTabla();
        });
    }

    @FXML
    void editarTarea(ActionEvent event) {
        if (tablaList.getSelectionModel().getSelectedItem() != null) {
            Tarea tarea = tablaList.getSelectionModel().getSelectedItem();
            Dialogos.editarTarea(tarea);
            rellenarTabla();
            tablaList.getSelectionModel().clearSelection();
        } else {
            Dialogos.alertaVentana("Alerta Operacion", "Alerta no se ha seleccionado una tarea",
                    "Se debe seleccionar una tarea previa para ser editada");
        }
    }

    @FXML
    void eliminarTarea(ActionEvent event) {
        if (tablaList.getSelectionModel().getSelectedItem() != null) {
            if (Dialogos.confirmacion()) {
                Tarea tarea = tablaList.getSelectionModel().getSelectedItem();
                tareasArrayListado.remove(tarea);
            }
            tablaList.getSelectionModel().clearSelection();
        } else {
            Dialogos.alertaVentana("Alerta Operacion", "Alerta no se ha seleccionado una tarea",
                    "Se debe seleccionar una tarea previa para ser eliminada");
        }
    }

    @FXML
    void nuevaTarea(ActionEvent event) {
        Tarea tarea = Dialogos.nuevaTarea();
        if (tarea != null) {
            tareasArrayListado.add(tarea);
            rellenarTabla();
            Dialogos.textDialog("Informacion", "Nueva tarea añadida",
                    "La tarea se ha añadido con exito, su estado es: " + Estado.PENDIENTE.toString(), false);
        }
    }

    private void rellenarTabla() {
        for (Tarea tarea : tareasArrayListado) {
            if (tarea.getEstado().equals(Estado.COMPLETADO.toString())) {
                tareasListComp.add(tarea);
            }
            if (tarea.getEstado().equals(Estado.PENDIENTE.toString())) {
                tareasListPend.add(tarea);
            }
        }
        tareasArrayListado.clear();
        switch (boxFiltro.getValue()) {
            case TODO -> {
                tareasArrayListado.addAll(tareasListComp);
                tareasArrayListado.addAll(tareasListPend);
                tareasListComp.clear();
                tareasListPend.clear();
            }
            case PENDIENTE -> {
                tareasArrayListado.addAll(tareasListPend);
                tareasListPend.clear();
            }
            case COMPLETADO -> {
                tareasArrayListado.addAll(tareasListComp);
                tareasListComp.clear();
            }
            default -> {
                Dialogos.errorDialog("ERROR", "Error en la seleccion",
                        "Error. No se pudo seleccionar ninguna opcion de estado", null);
                System.out.println("Error. No se pudo seleccionar ninguna opcion");
            }
        }
        Collections.sort(tareasArrayListado);
    }

    @FXML
    void mostrarInformacion(ActionEvent event) {
        Dialogos.textDialog("Informacion", "Informacion y datos sobre My To-Do List",
                "Nombre: My To-Do List\n" + "Autor: Hector Santandreu Martinez\n" + "Version: 1.0.0\n" +
                        "Copyright: Copyright (c) 2024 Todos los derechos reservados.\n" +
                        "Descripción: Un programa que recoge texto y los pone en una tabla, para tener una lista de tareas. " +
                        "Consta de 3 botones uno para añadir una tarea nueva, un boton para editar la tarea seleccionada y otro " +
                        "para borrar la tarea seleccionada. También contiene una caja de texto, que filtra las tareas segun su estado. " +
                        "Se puede exportar los datos de la tabla de tareas, y tambien importarlos de un archivo previo creado antes. " +
                        "Si se importa un archivo, no se sobrescribe el contenido de la tabla sino que se añadira con las tareas, que " +
                        "puedan existir combiando las tareas. El formato del archivo a exportar e improtar es de tipo XML, para facilitar " +
                        "su recuperacion o modificacion de los datos en el caso de no poder usar el programa.",
                true);
    }

    @FXML
    void exportarXML(ActionEvent event) {
        ArrayList<Tarea> listaExportar = new ArrayList<>();
        listaExportar.addAll(tareasArrayListado);
        listaExportar.addAll(tareasListComp);
        listaExportar.addAll(tareasListPend);
        Collections.sort(listaExportar);
        Stage stage = Application_ToDoList.getStagePrincipal();
        File archivo = Dialogos.seleccionarArchivo(stage, "Guardar Archivo XML", "xml", true);
        if (archivo != null) {
            ArchivoXML.exportar(listaExportar, archivo);
            Dialogos.textDialog("Informacion", "Se han exportado los datos con exito ",
                    "La exportacion se ha realizado correctamente los datos guardados.\nRuta del archivo guardado:\n"
                            + archivo.getAbsolutePath().toString(), true);
        }
    }

    @FXML
    void importarXML(ActionEvent event) {
        Stage stage = Application_ToDoList.getStagePrincipal();
        File archivo = Dialogos.seleccionarArchivo(stage, "Abrir Archivo XML", "xml", false);
        if (archivo != null) {
            tareasArrayListado.addAll(ArchivoXML.importar(archivo));
            rellenarTabla();
            Dialogos.textDialog("Informacion", "Se han importado los datos con exito",
                    "La importacion se ha realizado correctamente los datos actualizados."
                            + "\nArchivo importado:\n" + archivo.getAbsolutePath().toString(), true);
        }
    }

    @FXML
    void salir(ActionEvent event) {
        System.exit(0);
    }

}
