package monitoreo;

import java.time.LocalDateTime;

public class NodoMonitoreo {
    private final String nombre;
    private final BusEventos bus;

    public NodoMonitoreo(String nombre, BusEventos bus) {
        if (nombre == null || nombre.isBlank() || bus == null) {
            throw new IllegalArgumentException("Los datos del nodo son obligatorios.");
        }

        this.nombre = nombre;
        this.bus = bus;
    }

    public void detectarIncidencia(
            TipoAlerta tipo,
            int severidad,
            String descripcion
    ) {
        EventoSistema evento = new EventoSistema(
                tipo,
                severidad,
                "[" + nombre + "] " + descripcion,
                LocalDateTime.now()
        );

        System.out.println("\n[NODO " + nombre + "] Incidencia detectada.");
        bus.publicar(evento);
    }
}