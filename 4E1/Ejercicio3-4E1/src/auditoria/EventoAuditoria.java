package auditoria;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EventoAuditoria {

    private final String operacion;
    private final String detalle;
    private final LocalDateTime fecha;

    public EventoAuditoria(String operacion, String detalle) {
        this.operacion = operacion;
        this.detalle = detalle;
        this.fecha = LocalDateTime.now();
    }

    public String getOperacion() {
        return operacion;
    }

    public String getDetalle() {
        return detalle;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "[" + fecha.format(formato) + "] "
                + operacion + " - " + detalle;
    }
}