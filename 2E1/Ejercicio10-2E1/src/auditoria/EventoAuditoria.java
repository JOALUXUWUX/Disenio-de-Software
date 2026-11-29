
package auditoria;

import java.time.Instant;

public class EventoAuditoria {

    private final long id;
    private final String idSesion;
    private final String operador;
    private final String accion;
    private final Instant marcaTemporal;

    public EventoAuditoria(long id, String idSesion, String operador,
                           String accion, Instant marcaTemporal) {
        this.id = id;
        this.idSesion = idSesion;
        this.operador = operador;
        this.accion = accion;
        this.marcaTemporal = marcaTemporal;
    }

    public long getId() {
        return id;
    }

    public String getIdSesion() {
        return idSesion;
    }

    public String getOperador() {
        return operador;
    }

    public String getAccion() {
        return accion;
    }

    public Instant getMarcaTemporal() {
        return marcaTemporal;
    }

    @Override
    public String toString() {
        return "Evento #" + id
                + " | Sesion: " + idSesion
                + " | Operador: " + operador
                + " | Accion: " + accion
                + " | Fecha: " + marcaTemporal;
    }
}
