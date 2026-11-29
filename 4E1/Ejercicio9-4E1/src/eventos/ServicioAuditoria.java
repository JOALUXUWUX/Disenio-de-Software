package eventos;

public class ServicioAuditoria implements ObservadorEvento {

    @Override
    public void recibirEvento(Evento evento) {
        System.out.println("\n[AUDITORÍA] Evento recibido:");
        System.out.println("Tipo: " + evento.getTipo());
        System.out.println("Datos: " + evento.getPayload());
        System.out.println("Fecha: " + evento.getFecha());
        System.out.println("Registro de auditoría completado.");
    }
}