package org.example.controlmenu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Menu;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Button;

import java.io.File;
import java.net.URL;

public class VentanaMenuController {

    @FXML
    private Menu archivo;

    @FXML
    private Menu ayuda;

    @FXML
    private Menu edicion;

    @FXML
    private Menu interrogante;

    @FXML
    private FlowPane panelBotones;

    @FXML
    private Menu ventanas;

    @FXML
    private Menu vista;

    @FXML
    public void initialize() {
        panelBotones.getChildren().clear();
        String rutaRecusos = "org/example/controlmenu/FotosVista";
        rellenar(recogerImagenesPaths(rutaRecusos));
    }

    @FXML
    void mostrarPanel(ActionEvent event) {
        panelBotones.getChildren().clear();
        String rutaRecusos = "org/example/controlmenu/";
        String carpeta = "FotosVista";

        if ((event.getSource()).equals(archivo)) {
            carpeta = "FotosArchivo";
        }
        if ((event.getSource()).equals(ayuda)) {
            carpeta = "FotosAyuda";
        }
        if ((event.getSource()).equals(edicion)) {
            carpeta = "FotosEditar";
        }
        if ((event.getSource()).equals(interrogante)) {
            carpeta = "FotosInterrogante";
        }
        if ((event.getSource()).equals(ventanas)) {
            carpeta = "FotosVentanas";
        }
        if ((event.getSource()).equals(vista)) {
            carpeta = "FotosVista";
        }
        rellenar(recogerImagenesPaths(rutaRecusos + carpeta));
    }

    public void rellenar(String[] imagenes) {
        Button newButton;
        for (String foto : imagenes) {
            newButton = new CreadorBoton(foto).cargarBoton();
            FlowPane.setMargin(newButton, new Insets(5.0, 5.0, 5.0, 5.0));
            panelBotones.getChildren().add(newButton);
        }
    }

    public String[] recogerImagenesPaths(String rutaRecusos) {
        URL dirURL = getClass().getClassLoader().getResource(rutaRecusos);

        if (dirURL == null) {
            System.out.println("Directorio no encontrado: " + rutaRecusos);
            return new String[0];
        }

        File carpeta = new File(dirURL.getFile());
        File[] imagenesRuta = carpeta.listFiles((file, name) ->
                name.toLowerCase().endsWith(".png") ||
                        name.toLowerCase().endsWith(".jpg") ||
                        name.toLowerCase().endsWith(".jpeg") ||
                        name.toLowerCase().endsWith(".gif")
        );

        if (imagenesRuta == null || imagenesRuta.length == 0) {
            return new String[0];
        }

        String[] rutas = new String[imagenesRuta.length];
        for (int i = 0; i < imagenesRuta.length; i++) {
            rutas[i] = "file:" + imagenesRuta[i].getAbsolutePath();
        }
        return rutas;
    }

}

