package cumplimiento;

import java.time.LocalDateTime;
import java.util.Objects;

public record EventoRiesgo(
        String identificadorCuenta,
        String titular,
        NivelRiesgo nivelAnterior,
        NivelRiesgo nivelNuevo,
        LocalDateTime fecha
) {
    public EventoRiesgo {
        if (identificadorCuenta == null || identificadorCuenta.isBlank()) {
            throw new IllegalArgumentException("El identificador de cuenta es obligatorio.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular es obligatorio.");
        }
        Objects.requireNonNull(nivelAnterior);
        Objects.requireNonNull(nivelNuevo);
        Objects.requireNonNull(fecha);
    }

    @Override
    public String toString() {
        return "Cuenta: " + identificadorCuenta +
                " | Titular: " + titular +
                " | Riesgo anterior: " + nivelAnterior +
                " | Riesgo nuevo: " + nivelNuevo +
                " | Fecha: " + fecha;
    }
}