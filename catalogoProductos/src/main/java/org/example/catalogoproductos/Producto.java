package org.example.catalogoproductos;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class Producto {
    private final HBox catalogo = new HBox();
    private final String nombre;
    private final String descripcion;
    private final double precio;
    private final String imagen;

    public Producto(String nombre, String descripcion, double precio, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
        ImageView imageView = new ImageView(new Image(imagen));
        imageView.setFitWidth(50.0);
        imageView.setFitHeight(50.0);
        catalogo.getChildren().add(imageView);
        catalogo.getChildren().add(new Label(" " + this.nombre + " Precio: " + this.precio + "€"));
    }

    public Producto clonar() {
        return new Producto(this.nombre, this.descripcion, this.precio, this.imagen);
    }

    public HBox getCatalogo() {
        return catalogo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public String getImagen() {
        return imagen;
    }
}
