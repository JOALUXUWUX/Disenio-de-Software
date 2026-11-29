package notificaciones;

public class NotificacionSMS implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando mensaje SMS...");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado correctamente.");
    }
}