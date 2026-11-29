package auditoria;

public interface SujetoAuditoria {
    void registrarObservador(ObservadorAuditoria observador);
    void eliminarObservador(ObservadorAuditoria observador);
    void notificarObservadores(EventoAuditoria evento);
}