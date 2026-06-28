package org.example.listatareastodolist;

public class Tarea implements Comparable<Tarea> {
    private String estado;
    private String tareaTexto;

    public Tarea() {
    }

    public Tarea(String estado, String tareaTexto) {
        this.estado = estado;
        this.tareaTexto = tareaTexto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTareaTexto() {
        return tareaTexto;
    }

    public void setTareaTexto(String tareaTexto) {
        this.tareaTexto = tareaTexto;
    }

    @Override
    public int compareTo(Tarea tarea) {
        return Integer.compare(this.getTareaTexto().charAt(0), tarea.getTareaTexto().charAt(0));
    }
}
