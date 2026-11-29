package cumplimiento;

import java.time.LocalDateTime;
import java.util.UUID;

public record EventoRiesgo(
        UUID idEvento,
        String idCliente,
        String nombreCliente,
        NivelRiesgo riesgoAnterior,
        NivelRiesgo riesgoNuevo,
        LocalDateTime fecha
) {
    public EventoRiesgo {
        if (idEvento == null) {
            throw new IllegalArgumentException("El identificador del evento es obligatorio.");
        }
        if (idCliente == null || idCliente.isBlank()) {
            throw new IllegalArgumentException("El ID del cliente es obligatorio.");
        }
        if (nombreCliente == null || nombreCliente.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (riesgoAnterior == null || riesgoNuevo == null || fecha == null) {
            throw new IllegalArgumentException("Los datos del evento son obligatorios.");
        }
    }

    @Override
    public String toString() {
        return "Evento: " + idEvento +
                " | Cliente: " + nombreCliente +
                " | Riesgo anterior: " + riesgoAnterior +
                " | Riesgo nuevo: " + riesgoNuevo +
                " | Fecha: " + fecha;
    }
}