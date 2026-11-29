package cumplimiento;

import java.time.LocalDateTime;
import java.util.UUID;

public record RegistroNotificacion(
        UUID idEvento,
        String nombreObservador,
        EstadoNotificacion estado,
        String detalle,
        LocalDateTime fecha
) {
    public RegistroNotificacion {
        if (idEvento == null || nombreObservador == null || nombreObservador.isBlank()
                || estado == null || detalle == null || fecha == null) {
            throw new IllegalArgumentException("Los datos del registro son obligatorios.");
        }
    }

    public enum EstadoNotificacion {
        EXITOSA,
        INCIDENCIA
    }

    @Override
    public String toString() {
        return "[" + estado + "] " + nombreObservador +
                " | Evento: " + idEvento +
                " | Detalle: " + detalle +
                " | Fecha: " + fecha;
    }
}