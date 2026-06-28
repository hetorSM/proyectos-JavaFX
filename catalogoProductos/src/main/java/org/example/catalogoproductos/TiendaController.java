package org.example.catalogoproductos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableListBase;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.event.ActionEvent;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class TiendaController {

    @FXML
    private Label carritoNumero;

    @FXML
    private Label carritoPrecio;

    @FXML
    private Label detalleDescripcion;

    @FXML
    private Label detalleNombre;

    @FXML
    private Label detallePrecio;

    @FXML
    private ImageView imagen;

    @FXML
    private ListView<HBox> listaCarrito;

    @FXML
    private ListView<HBox> listaCatalogo;

    @FXML
    private MenuItem mostrarInfo;

    @FXML
    private MenuItem salir;

    private ObservableList<Producto> catalogoProductos = FXCollections.observableArrayList();
    private ObservableList<Producto> carritoProductos = FXCollections.observableArrayList();
    private ObservableList<HBox> catalogoBox = FXCollections.observableArrayList();
    private double precioTotalCarrito;

    @FXML
    public void initialize() {
        cargarProductosIniciales();
        for (Producto producto : catalogoProductos) {
            catalogoBox.add(producto.getCatalogo());
        }
        listaCatalogo.setItems(catalogoBox);
        listaCatalogo.setOnMousePressed(
                mouseEvent -> {
                    HBox hBox = listaCatalogo.getSelectionModel().getSelectedItem();
                    if (hBox != null) {
                        for (Producto producto : catalogoProductos) {
                            if (producto.getCatalogo() == hBox) {
                                mostrarDetalleProducto(producto);
                                break;
                            }

                        }
                    } else {
                        alertaVentana("Alerta Catalogo", "Alerta seleccionar un producto",
                                "No se ha podido encontrar el producto seleccionado del catalogo.");
                    }
                    listaCarrito.getSelectionModel().clearSelection();
                }
        );
        listaCarrito.setOnMousePressed(
                mouseEvent -> {
                    HBox hBox = listaCarrito.getSelectionModel().getSelectedItem();
                    if (hBox != null) {
                        for (Producto producto : carritoProductos) {
                            if (producto.getCatalogo() == hBox) {
                                mostrarDetalleProducto(producto);
                                break;
                            }

                        }
                    } else {
                        alertaVentana("Alerta Carrito", "Alerta seleccionar un producto",
                                "No se ha podido encontrar el producto seleccionado del carrito, agrege un producto del catalogo.");
                    }
                    listaCatalogo.getSelectionModel().clearSelection();
                }
        );
        mostrarInfo.setOnAction(event -> textDialog());
        salir.setOnAction(event -> System.exit(0));
        calcularTotal();
    }

    private void mostrarDetalleProducto(Producto producto) {
        detalleNombre.setText("Nombre: " + producto.getNombre());
        detalleDescripcion.setText("Descripción: " + producto.getDescripcion());
        detallePrecio.setText("Precio: " + String.format("%.2f", producto.getPrecio()) + "€");
        imagen.setImage(new Image(producto.getImagen()));
    }

    private String calcularTotal() {
        double precioTotal = 0;
        int cont = 0;
        for (Producto producto : carritoProductos) {
            precioTotal += producto.getPrecio();
            cont++;
        }
        precioTotalCarrito = precioTotal;
        carritoNumero.setText("Productos: " + cont);
        carritoPrecio.setText("Precio total: " + String.format("%.2f", precioTotal) + "€");
        return "Productos: " + cont + "\nPrecio total: " + String.format("%.2f", precioTotal) + "€";
    }

    @FXML
    void agregarAlCarrito(ActionEvent event) {
        HBox hBox = listaCatalogo.getSelectionModel().getSelectedItem();
        if (hBox != null) {
            for (Producto producto : catalogoProductos) {
                if (producto.getCatalogo() == hBox) {
                    Producto carritoProducto = producto.clonar();
                    carritoProductos.add(carritoProducto);
                    listaCarrito.getItems().add(carritoProducto.getCatalogo());
                    break;
                }
            }
        } else {
            alertaVentana("Alerta Catalogo", "Alerta al agregar un producto al carrito",
                    "No se ha seleccionado ningun producto del catalogo, seleccione un producto para agregar.");
        }
        listaCatalogo.getSelectionModel().clearSelection();
        listaCarrito.getSelectionModel().clearSelection();
        calcularTotal();
    }

    @FXML
    void eliminarDelCarrito(ActionEvent event) {
        HBox hBox = listaCarrito.getSelectionModel().getSelectedItem();
        if (hBox != null) {
            Producto productoAEliminar = null;
            for (Producto producto : carritoProductos) {
                if (producto.getCatalogo() == hBox) {
                    productoAEliminar = producto;
                    break;
                }
            }
            if (productoAEliminar != null) {
                carritoProductos.remove(productoAEliminar);
                listaCarrito.getItems().remove(hBox);
            }
        } else {
            alertaVentana("Alerta Carrito", "Alerta al eliminar un producto al carrito",
                    "No se ha seleccionado ningun producto del carrito, seleccione un producto para borrar.");
        }
        listaCarrito.getSelectionModel().clearSelection();
        listaCatalogo.getSelectionModel().clearSelection();
        calcularTotal();
    }

    @FXML
    void comprarCarrito(ActionEvent event) {
        String mensage = calcularTotal();
        boolean pagar;
        if (precioTotalCarrito > 0) {
            pagar = textDialogPagar("Pagar Carrito de compras",
                    "El contenido del carrito a pagar", mensage);
            if (pagar) {
                carritoProductos.clear();
                listaCarrito.getItems().clear();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
                stage.getIcons().add(new Image(this.getClass().getResource("logo.png").toString()));
                alert.setTitle("Informacion Compra Terminada");
                alert.setHeaderText("Pago realizado. ¡Gracias por su compra!");
                alert.setContentText("El pago se realizo con exito.Disfrute de sus productos, vuelva cuando quiera para comprar nuestros productos.");
                alert.showAndWait();
            }
        } else {
            alertaVentana("Alerta Comprar", "Alerta no hay ningun producto en el carrito",
                    "No se ha añadido ningun producto del catalogo, seleccione un producto para agregar y poder comprar el carrito.");
        }
        listaCarrito.getSelectionModel().clearSelection();
        listaCatalogo.getSelectionModel().clearSelection();
    }

    public boolean textDialogPagar(String titulo, String cabecera, String texto) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(this.getClass().getResource("logo.png").toString()));
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        Label label = new Label("Escoja tipo de pago:");
        String listaText[] = new String[]{"Tarjeta de crédito", "Visa", "Mastercard", "PayPal",
                "E-Wallet (wallets o monederos digitales)", "Bizum", "Transferencia bancaria",
                "Contra reembolso", "Pago aplazado", "Criptomonedas", "Otras tarjetas y metodos de pago"};
        ObservableList<String> metodosPago = FXCollections.observableArrayList(listaText);
        ChoiceBox<String> box = new ChoiceBox<>(metodosPago);
        box.setValue(metodosPago.get(0));
        Label label2 = new Label(texto + "\nEl metodo de pago es: " + box.getValue());

        box.setOnAction(event -> label2.setText(texto + "\nEl metodo de pago es: " + box.getValue()));
        box.setMaxWidth(Double.MAX_VALUE);
        box.setMaxHeight(Double.MAX_VALUE);
        GridPane.setVgrow(box, Priority.ALWAYS);
        GridPane.setHgrow(box, Priority.ALWAYS);
        GridPane expContent = new GridPane();
        expContent.setMaxWidth(Double.MAX_VALUE);
        expContent.add(label, 0, 0);
        expContent.add(box, 0, 1);
        expContent.add(label2, 0, 2);
        alert.getDialogPane().setExpandableContent(expContent);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.get() == ButtonType.OK) {
            return true;
        } else {
            return false;
        }
    }

    public void alertaVentana(String titulo, String cabecera, String texto) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(this.getClass().getResource("logo.png").toString()));
        alert.setTitle(titulo);
        alert.setHeaderText(cabecera);
        alert.setContentText(texto);
        alert.showAndWait();
    }

    public void textDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(this.getClass().getResource("logo.png").toString()));
        alert.setTitle("Informacion");
        alert.setHeaderText("Programa: Tienda de compras online");
        Label label = new Label("Informacion sobre este programa:");
        TextArea textArea = new TextArea("Nombre: Tienda de compras online\n" + "Autor: Hector Santandreu Martinez\n"
                + "Version: 1.0.0\n" + "Copyright: Copyright (c) 2024 Todos los derechos reservados.\n" +
                "Descripción: Un programa que pone dos listas de imagenes y textos, para tener un catalogo de productos " +
                "y un carrito de compra. Consta de 2 botones uno para añadir un producto al carrito, y otro para borrar " +
                "el producto seleccionado del carrito. También contiene una caja con una imagen y textos, que muestra la informacion " +
                "del producto seleccionado. Y otra caja para mostrar informacion del carrito, de cuantos producto se han " +
                "agregado y el precio total del carrito.");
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
        alert.showAndWait();
    }

    private void cargarProductosIniciales() {
        String ruta = String.valueOf(CatalogoApplication.class.getResource("catalogo")) + "/";
        catalogoProductos.addAll(
                new Producto("Caja de Cartón", "Una caja útil para guardar cosas y que el gato se entretenga.", 3.82, ruta + "cajacarton.jpg"),
                new Producto("Cámara", "Cámara de alta resolución para fotos y videos, ya no hay escusa para llenar el albun familiar.", 299.99, ruta + "camara.jpg"),
                new Producto("Chocolate", "Barra de chocolate deliciosa y nutritiva.", 2.50, ruta + "chocolate.jpg"),
                new Producto("Coche deportivo", "Un coche de alta gama para correr por las carreteras y coleccionar esta belleza.", 1000.99, ruta + "coche.jpg"),
                new Producto("Daga del Príncipe de Persia", "Arma icónica de la saga, perfecta para untar la mantequilla.", 150.45, ruta + "dagaprincipedepersia.jpg"),
                new Producto("Caparazón Azul", "El caparazón más temido en Mario Kart, ya puedes vengarte de tu vecino en las carreras.", 75.20, ruta + "El caparazon azul de Super Mario Kart.jpg"),
                new Producto("Hongos de Super Mario", "Experimenta el poder cambiar de tamaño quien lo usa con varios hongos.", 310.12, ruta + "El hongos de Super Mario.jpg"),
                new Producto("Espada Láser", "El arma preferida de los caballeros de la luz y oscuridad, perfecto para lampara de noche mientras lees por la noche.", 100.00, ruta + "Espada Laser.png"),
                new Producto("Espadas del Caos", "Armas legendarias de Kratos, ya puedes luchar al nivel de los dioses o cortar la carne al mismo tiempo que se cocina.", 115.00, ruta + "espadasdelcaos.jpg"),
                new Producto("Flor de Fuego", "Te permite lanzar bolas de fuego, ya es hora de ser un super heroe o ahorrar en la factura de gas y luz, teniendo fuego para calentar la casa y la comida.", 47.00, ruta + "florfuego.jpg"),
                new Producto("Hielo", "¡Cuidado, es muy frío! Las bebidas ya no estaran calientes, difruta de una bebida bien fria a tu gusto.", 0.99, ruta + "hielo.jpg"),
                new Producto("Huevos", "Perfectos para un desayuno saludable, para hacer una deliciosa tortilla o huevos revueltos.", 3.50, ruta + "huevos.jpg"),
                new Producto("Estrella de Super Mario", "Te hace invencible durante un tiempo e ir muy rapido para no llegar tarde.", 70.00, ruta + "La Estrella de Super Mario.png"),
                new Producto("Master Ball", "La mejor pokébola que hay, ya pudes atrapar a ese karterpi o magikarp con estilo, no hace falta usarlo en legendarios esos con una ultraball sobra.", 1000.00, ruta + "La Master Ball de Pokemon.jpg"),
                new Producto("Anillos de Sonic", "Objetos coleccionables en Sonic, corre en comprarlos antes que ese erizo azul.", 65.00, ruta + "Los Anillos de Sonic.png"),
                new Producto("Manzana", "Una fruta saludable y deliciosa, a los shinigamis les vuelve locos estas frutas rojas, les encantan.", 1.20, ruta + "manzana.jpg"),
                new Producto("Master Chief", "Hazte con una legendaria armadura como la que usa el soldado John-117.", 500.00, ruta + "Master-Chief-PNG-Image.png"),
                new Producto("Master Sword", "La espada legendaria de Link. Ya reparada muchas veces pero sirve para salvar el mundo o de centro de mesa para visitas.", 80.99, ruta + "MasterSWORD.jpg"),
                new Producto("Nave Espacial", "¿A que esperas? Deja de posponer ese viaje de ir a ver mundo, o en este caso ver el cosmos y visita a E.T.", 4295.30, ruta + "nave.jpg"),
                new Producto("Pistola de Portales", "Crea portales para viajar mas rapido, o dar unos saltos de olimpiadas. Cuidado donde apuntes no sea que acabes en la luna.", 171.45, ruta + "pistolaportales.jpg"),
                new Producto("Robot Pintor", "¿Nunca has soñado con ser un pintor o dibujante? Si soñaste con eso y fracasaste en artes, tranquilo un robot con inteligencia artificial puede hacer tu sueño realidad.", 150.98, ruta + "robot.jpeg"),
                new Producto("Roca", "Una roca especial para coleccionar. Pero mas bien una decoracion exterior mas natural o un simple tope de puerta.", 5.00, ruta + "roca.jpg"),
                new Producto("Samus", "¿Te gustaria llevar el mismo trage que el de Metroid? Pues no esperes mas y disfruta con amigos haciendo carreras de bolitas de metal.", 460.80, ruta + "samus.jpg"),
                new Producto("Satélite", "Un viejo satélite Ruso de la Guerra fria del estado Sovietico.", 129.33, ruta + "satelite.png"),
                new Producto("Tanque", "Un tanque Ruso que aun funciona y ¡todavia tiene municion real!.", 140.86, ruta + "tanque.jpg"),
                new Producto("Tren", "Un tren de vapor, una maquina clasica para coleccionar y presumir.", 130.00, ruta + "tren.jpg"),
                new Producto("Trigo", "Ingrediente esencial para hacer hariana y cocinar con el.", 2.01, ruta + "trigo.jpg")
        );
    }
}
