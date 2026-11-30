package cumplimiento;

import java.time.LocalDateTime;
import java.util.Objects;

public record RegistroAuditoria(
        String sistemaNotificado,
        String identificadorCuenta,
        NivelRiesgo nivelNuevo,
        boolean exitoso,
        String detalle,
        LocalDateTime fecha
) {
    public RegistroAuditoria {
        if (sistemaNotificado == null || sistemaNotificado.isBlank()) {
            throw new IllegalArgumentException("El nombre del sistema es obligatorio.");
        }
        if (identificadorCuenta == null || identificadorCuenta.isBlank()) {
            throw new IllegalArgumentException("El identificador de cuenta es obligatorio.");
        }
        Objects.requireNonNull(nivelNuevo);
        Objects.requireNonNull(fecha);
        detalle = Objects.requireNonNullElse(detalle, "");
    }

    @Override
    public String toString() {
        return "[" + (exitoso ? "EXITOSO" : "INCIDENCIA") + "] " +
                "Sistema: " + sistemaNotificado +
                " | Cuenta: " + identificadorCuenta +
                " | Nivel: " + nivelNuevo +
                " | Detalle: " + detalle +
                " | Fecha: " + fecha;
    }
}