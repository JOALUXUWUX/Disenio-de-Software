package eventos;

public class ServicioNotificaciones implements ObservadorEvento {

    @Override
    public void recibirEvento(Evento evento) {
        System.out.println("\n[NOTIFICACIONES] Procesando evento: " + evento.getTipo());

        switch (evento.getTipo()) {
            case "UsuarioRegistrado" -> {
                String nombre = (String) evento.getPayload().get("nombre");
                String correo = (String) evento.getPayload().get("correo");

                System.out.println("Nuevo usuario registrado: " + nombre);
                System.out.println("Notificación enviada a: " + correo);
            }

            case "PagoAprobado" -> {
                int idPago = (int) evento.getPayload().get("idPago");
                double monto = (double) evento.getPayload().get("monto");

                System.out.println("Pago aprobado: " + idPago);
                System.out.println("Notificación de pago enviada. Monto: $" + monto);
            }

            default -> System.out.println("Evento sin acción de notificación.");
        }
    }
}