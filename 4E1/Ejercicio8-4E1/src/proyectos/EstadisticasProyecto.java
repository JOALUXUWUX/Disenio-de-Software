package proyectos;

import java.util.EnumMap;
import java.util.Map;

public class EstadisticasProyecto implements ObservadorTarea {
    private final Map<EstadoTarea, Integer> cambiosPorEstado;

    public EstadisticasProyecto() {
        cambiosPorEstado = new EnumMap<>(EstadoTarea.class);

        for (EstadoTarea estado : EstadoTarea.values()) {
            cambiosPorEstado.put(estado, 0);
        }
    }

    @Override
    public void recibirCambio(EventoTarea evento) {
        EstadoTarea nuevoEstado = evento.getEstadoNuevo();

        cambiosPorEstado.put(
                nuevoEstado,
                cambiosPorEstado.get(nuevoEstado) + 1
        );

        System.out.println("\n[ESTADÍSTICAS DEL PROYECTO]");
        System.out.println("Se registró un cambio para: " + evento.getNombreTarea());
        System.out.println("Nuevo estado: " + nuevoEstado);
        mostrarEstadisticas();
    }

    public void mostrarEstadisticas() {
        System.out.println("Cantidad de cambios por estado:");

        for (EstadoTarea estado : EstadoTarea.values()) {
            System.out.println(estado + ": " + cambiosPorEstado.get(estado));
        }
    }
}