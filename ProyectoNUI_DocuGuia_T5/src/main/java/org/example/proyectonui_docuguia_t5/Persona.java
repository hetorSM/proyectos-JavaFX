package org.example.proyectonui_docuguia_t5;

import org.opencv.core.Rect;

public class Persona {
    private int id;
    private String emocion;
    private Rect rostro; // Coordenadas del rostro

    public Persona(int id, String emocion, Rect rostro) {
        this.id = id;
        this.emocion = emocion;
        this.rostro = rostro;
    }

    public int getId() {
        return id;
    }

    public String getEmocion() {
        return emocion;
    }

    public void setEmocion(String emocion) {
        this.emocion = emocion;
    }

    public Rect getRostro() {
        return rostro;
    }

    public void setRostro(Rect rostro) {
        this.rostro = rostro;
    }

    @Override
    public String toString() {
        return "Persona{" + "id=" + id + ", emocion='" + emocion + ", rostro=" + rostro + '}';
    }
}

