package notificaciones;

public class ServicioNotificaciones {
    private final Notificacion notificacion;

    public ServicioNotificaciones(Notificacion notificacion) {
        this.notificacion = notificacion;
    }

    public void enviarNotificacion(String mensaje) {
        notificacion.enviar(mensaje);
    }
}