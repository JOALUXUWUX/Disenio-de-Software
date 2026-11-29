package notificaciones;

public class NotificacionEmail implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando correo electrónico...");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Correo enviado correctamente.");
    }
}