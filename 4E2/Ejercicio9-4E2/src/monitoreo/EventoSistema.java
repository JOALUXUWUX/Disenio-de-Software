package monitoreo;

import java.time.LocalDateTime;

public record EventoSistema(
        TipoAlerta tipo,
        int codigoSeveridad,
        String descripcion,
        LocalDateTime fecha
) {
    public EventoSistema {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de alerta es obligatorio.");
        }
        if (codigoSeveridad < 1 || codigoSeveridad > 5) {
            throw new IllegalArgumentException("La severidad debe estar entre 1 y 5.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción es obligatoria.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo +
                " | Severidad: " + codigoSeveridad +
                " | Descripción: " + descripcion +
                " | Fecha: " + fecha;
    }
}