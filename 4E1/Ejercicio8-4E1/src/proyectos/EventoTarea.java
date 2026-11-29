package proyectos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EventoTarea {
    private final String nombreTarea;
    private final EstadoTarea estadoAnterior;
    private final EstadoTarea estadoNuevo;
    private final LocalDateTime fecha;

    public EventoTarea(String nombreTarea, EstadoTarea estadoAnterior, EstadoTarea estadoNuevo) {
        this.nombreTarea = nombreTarea;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.fecha = LocalDateTime.now();
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public EstadoTarea getEstadoAnterior() {
        return estadoAnterior;
    }

    public EstadoTarea getEstadoNuevo() {
        return estadoNuevo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "[" + fecha.format(formato) + "] Tarea: " + nombreTarea
                + " | Estado anterior: " + estadoAnterior
                + " | Estado nuevo: " + estadoNuevo;
    }
}