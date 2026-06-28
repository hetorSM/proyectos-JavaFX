package org.example.listatareastodolist;

public enum Estado {
    TODO("Todo"), PENDIENTE("Pendiente"), COMPLETADO("Completado");

    private Estado(final String texto) {
        this.texto = texto;
    }

    private String texto;

    public String getTexto() {
        return texto;
    }

    @Override
    public String toString() {
        return texto ;
    }
}
