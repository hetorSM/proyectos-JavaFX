package org.example.gestionreservas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javax.help.HelpBroker;
import javax.help.HelpSet;
import java.io.IOException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase principal de la aplicación de gestión de reservas.
 * Se encarga de inicializar la interfaz gráfica y manejar la navegación entre ventanas.
 *
 * @author Hector Santandreu Martinez
 * @version 1.0
 * @since 2025-02-17
 */
public class AppReservas extends Application {
    private static Stage stage;
    private static Registro registro;
    private static final String[] ventanaTitulo = new String[]{"Formulario de reservas en el Instituto María Enríquez",
            "Registro de la reserva en el Instituto María Enríquez"};
    private static final String[] ventana = new String[]{"hello-view", "mostrar-view"};

    /**
     * Inicia la aplicación y carga la ventana inicial.
     *
     * @param stage1 El escenario principal de la aplicación.
     */
    @Override
    public void start(Stage stage1) {
        stage = stage1;
        volverPanelPrincipal(0, 0);
    }

    /**
     * Método principal de la aplicación.
     * Lanza la interfaz gráfica.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        launch();
        System.exit(0);
    }

    /**
     * Cambia la ventana actual a otra definida por los parámetros.
     *
     * @param index  Índice de la ventana en el array ventana.
     * @param titulo Índice del título en el array ventanaTitulo.
     */
    public static void volverPanelPrincipal(int index, int titulo) {
        if (index < 0 || index >= ventana.length) index = 0;
        if (titulo < 0 || titulo >= ventanaTitulo.length) titulo = 0;
        try {
            Stage stage = AppReservas.getStage();
            stage.close();
            Stage stage2 = new Stage();
            AppReservas.setStage(stage2);
            stage2.setTitle(ventanaTitulo[titulo]);
            stage2.setScene(new Scene(new FXMLLoader(AppReservas.class.getResource(ventana[index] + ".fxml")).load()));
            stage2.show();
        } catch (IOException e) {
            Logger.getLogger(AppReservas.class.getName()).log(Level.SEVERE, e.getLocalizedMessage(), e);
        }
    }

    /**
     * Muestra la ventana de ayuda utilizando JavaHelp.
     */
    public static void verAyuda() {
        try {
            String helpsetPath = "help/Helpset.hs";
            URL helpsetUrl = AppReservas.class.getResource(helpsetPath);
            HelpSet helpSet = new HelpSet(null, helpsetUrl);
            HelpBroker helpBroker = helpSet.createHelpBroker();
            helpBroker.setDisplayed(true);
        } catch (Exception e) {
            Logger.getLogger(AppReservas.class.getName()).log(Level.SEVERE, e.getLocalizedMessage(), e);
        }
    }

    /**
     * Obtiene el objeto Registro actual.
     *
     * @return El registro de la reserva.
     */
    public static Registro getRegistro() {
        return registro;
    }

    /**
     * Establece un nuevo objeto Registro en la aplicación.
     *
     * @param registro1 El nuevo registro de la reserva.
     */
    public static void setRegistro(Registro registro1) {
        registro = registro1;
    }

    /**
     * Obtiene el escenario principal de la aplicación.
     *
     * @return El objeto Stage principal.
     */
    public static Stage getStage() {
        return stage;
    }
    /**
     * Establece un nuevo escenario principal.
     *
     * @param stage1 El nuevo escenario a asignar.
     */
    public static void setStage(Stage stage1) {
        stage = stage1;
    }
}