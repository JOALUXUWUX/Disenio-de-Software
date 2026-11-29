package proyectos;

public class NotificadorCorreo implements ObservadorTarea {
    private final String destinatario;

    public NotificadorCorreo(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void recibirCambio(EventoTarea evento) {
        System.out.println("\n[NOTIFICACIÓN POR CORREO]");
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Asunto: Actualización de tarea");
        System.out.println("Mensaje: " + evento.getNombreTarea()
                + " cambió de " + evento.getEstadoAnterior()
                + " a " + evento.getEstadoNuevo() + ".");
        System.out.println("Correo enviado correctamente (simulación).");
    }
}