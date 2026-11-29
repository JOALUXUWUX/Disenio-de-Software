
package registro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroActividades {
    private static RegistroActividades instancia;

    private final List<Evento> eventos;

    private RegistroActividades() {
        eventos = new ArrayList<>();
    }

    public static synchronized RegistroActividades getInstancia() {
        if (instancia == null) {
            instancia = new RegistroActividades();
        }
        return instancia;
    }

    public synchronized void registrarEvento(String sector, String descripcion) {
        Evento evento = new Evento(sector, descripcion);
        eventos.add(evento);
        System.out.println("Actividad registrada: " + sector);
    }

    public synchronized List<Evento> obtenerHistorialCompleto() {
        return Collections.unmodifiableList(new ArrayList<>(eventos));
    }

    public synchronized List<Evento> filtrarPorSector(String sector) {
        if (sector == null || sector.isBlank()) {
            throw new IllegalArgumentException("El sector no puede estar vacio.");
        }

        List<Evento> resultado = new ArrayList<>();

        for (Evento evento : eventos) {
            if (evento.getSector().equalsIgnoreCase(sector)) {
                resultado.add(evento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized int obtenerCantidadEventos() {
        return eventos.size();
    }
}
