package auditoria;

public class AuditorConsola implements ObservadorAuditoria {

    @Override
    public void actualizar(EventoAuditoria evento) {
        System.out.println("\n[AUDITORÍA POR CONSOLA]");
        System.out.println(evento);
    }
}