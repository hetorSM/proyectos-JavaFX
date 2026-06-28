package org.example.proyectoinformet6p2;


import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class BaseData {
    private static final String URL = "jdbc:mysql://localhost:3306/notas_proyecto";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            System.out.println("Iniciando conecsion de la Base de datos");
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error al registrar el driver de MySQL: " + e);
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo al registrar el driver de MySQL", "El driver de MySQL no responde", e);
            return null;
        }
    }

    // Método para insertar un alumno
    public static boolean agregarAlumno(String nombre, String apellidos, String nombreProyecto, double nota) {
        String query = "INSERT INTO alumnos (nombre, apellidos, nombre_proyecto, nota) VALUES (?, ?, ?, ?)";
        Connection connection = getConnection();
        boolean correct = false;
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, nombre);
            statement.setString(2, apellidos);
            statement.setString(3, nombreProyecto);
            statement.setDouble(4, nota);
            statement.executeUpdate();
            System.out.println("Alumno agregado correctamente.");
            correct = true;
        } catch (SQLException e) {
            e.printStackTrace();
            Dialogos.errorDialog("Error", "Fallo al agregar alumno", "No se ha agregado un alumno", e);
        }
        cerrarConexion(connection);
        return correct;
    }

    public static void generarInforme() throws Exception {
        Connection connection = getConnection();
        // Cargar el archivo .jasper (previamente compilado con JasperSoft Studio)
        // String jasperPath =  "src/main/resources/reports/Coffee.jasper";
        // String jasperPath = "src/main/resources/org/example/proyectoinformet6p2/reports/Coffee.jasper";
        String jasperPath = BaseData.class.getResource("reports/Coffee.jasper").getPath();
        // Rellenar el informe con datos de la base de datos
        JasperPrint print = JasperFillManager.fillReport(jasperPath, null, connection);
        JasperViewer.viewReport(print, false);// Exportar a PDF
        cerrarConexion(connection);
    }

    public static void exportarPDF() throws Exception { // Exportar a PDF
        Connection connection = getConnection();
        String jasperPath = BaseData.class.getResource("reports/Coffee.jasper").getPath();
        JasperPrint print = JasperFillManager.fillReport(jasperPath, null, connection);
        File file = Dialogos.seleccionarArchivo(HelloApplication.getStage(), "Exportar PDF", "pdf", true);
        if (file == null) {
            Dialogos.alertaVentana("Alerta", "Se ha cancelado la exportacion", "Los datos generados para la exportacion se han perdido");
            cerrarConexion(connection);
            return;
        }
        String ruta_exportPDF = file.getPath();
        JasperExportManager.exportReportToPdfFile(print, ruta_exportPDF);
        cerrarConexion(connection);
        Dialogos.textDialog("Informacion", "Informacion sobre el informe exportar",
                "Los datos del informe se han exportar correctamente a un archivo PDF", false);
    }

    public static void exportarHTML() throws Exception { // Exportar a HTML
        Connection connection = getConnection();
        String jasperPath = BaseData.class.getResource("reports/Coffee.jasper").getPath();
        JasperPrint print = JasperFillManager.fillReport(jasperPath, null, connection);
        File file = Dialogos.seleccionarArchivo(HelloApplication.getStage(), "Exportar HTML", "html", true);
        if (file == null) {
            Dialogos.alertaVentana("Alerta", "Se ha cancelado la exportacion", "Los datos generados para la exportacion se han perdido");
            cerrarConexion(connection);
            return;
        }
        String ruta_exportHTML = file.getPath();
        JasperExportManager.exportReportToHtmlFile(print, ruta_exportHTML);
        cerrarConexion(connection);
        Dialogos.textDialog("Informacion", "Informacion sobre el informe exportar",
                "Los datos del informe se han exportar correctamente a un archivo HTML", false);
    }

    public static void cerrarConexion(Connection connection) {
        if (connection != null) {
            System.out.println("Cerrando la conexion establecida");
            try {
                connection.close();
                System.out.println("Conexion cerrada");
            } catch (SQLException e) {
                System.out.println("Error en cerrar la conexion");
                e.printStackTrace();
                Dialogos.errorDialog("Error", "Fallo al cerrar la conexion", "Error en cerrar la conexion", e);
            }
        }
    }

}
