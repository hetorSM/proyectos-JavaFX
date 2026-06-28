package org.example.gestionreservas;

/**
 * Clase que representa un registro de reserva en el sistema.
 * Contiene información sobre el evento, el solicitante y detalles adicionales.
 *
 * @author Hector Santandreu Martinez
 * @version 1.0
 * @since 2025-02-17
 */
public class Registro {
    String nombre, correo, fechaEvento, tipoEvento, numeroAsistentes, servicioAdicional, detallesEspecificos;

    /**
     * Constructor vacío de la clase `Registro`.
     */
    public Registro() {
    }

    /**
     * Obtiene el nombre del solicitante.
     *
     * @return Nombre del solicitante.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del solicitante.
     *
     * @param nombre Nombre del solicitante.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo del solicitante.
     *
     * @return Correo del solicitante.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo del solicitante.
     *
     * @param correo Correo del solicitante.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene la fecha del evento.
     *
     * @return Fecha del evento.
     */
    public String getFechaEvento() {
        return fechaEvento;
    }

    /**
     * Establece la fecha del evento.
     *
     * @param fechaEvento Fecha del evento.
     */
    public void setFechaEvento(String fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    /**
     * Obtiene el tipo de evento registrado.
     *
     * @return Tipo de evento.
     */
    public String getTipoEvento() {
        return tipoEvento;
    }

    /**
     * Establece el tipo de evento.
     *
     * @param tipoEvento Tipo de evento.
     */
    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    /**
     * Obtiene el número de asistentes del evento.
     *
     * @return Número de asistentes.
     */
    public String getNumeroAsistentes() {
        return numeroAsistentes;
    }

    /**
     * Establece el número de asistentes del evento.
     *
     * @param numeroAsistentes Número de asistentes.
     */
    public void setNumeroAsistentes(String numeroAsistentes) {
        this.numeroAsistentes = numeroAsistentes;
    }

    /**
     * Obtiene el servicio adicional solicitado.
     *
     * @return Servicio adicional seleccionado.
     */
    public String getServicioAdicional() {
        return servicioAdicional;
    }

    /**
     * Establece el servicio adicional solicitado.
     *
     * @param servicioAdicional Servicio adicional seleccionado.
     */
    public void setServicioAdicional(String servicioAdicional) {
        this.servicioAdicional = servicioAdicional;
    }

    /**
     * Obtiene los detalles específicos del evento.
     *
     * @return Detalles específicos.
     */
    public String getDetallesEspecificos() {
        return detallesEspecificos;
    }

    /**
     * Establece los detalles específicos del evento.
     *
     * @param detallesEspecificos Detalles específicos del evento.
     */
    public void setDetallesEspecificos(String detallesEspecificos) {
        this.detallesEspecificos = detallesEspecificos;
    }

    /**
     * Devuelve una representación en cadena de la reserva con todos sus datos.
     *
     * @return Información formateada de la reserva.
     */
    @Override
    public String toString() {
        return "Datos del Registro de la Reserva:\n" +
                "Nombre: " + nombre + "\n"
                + "Correo: " + correo + "\n"
                + "Fecha Evento: " + fechaEvento + "\n"
                + "Tipo de Evento: " + tipoEvento + "\n"
                + "Número de Asistentes: " + numeroAsistentes + "\n"
                + "Servicio Adicional: " + servicioAdicional + "\n"
                + "Detalles específicos: " + detallesEspecificos + "\n";
    }
}
