package notificaciones;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CreadorNotificacion creador;

        System.out.println("=== SISTEMA DE NOTIFICACIONES ===");
        System.out.println("1. Correo electrónico");
        System.out.println("2. Mensaje SMS");
        System.out.print("\nSeleccione un canal: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                creador = new CreadorEmail();
                break;
            case 2:
                creador = new CreadorSMS();
                break;
            default:
                System.out.println("Opción no válida.");
                scanner.close();
                return;
        }

        System.out.print("Ingrese el mensaje: ");
        String mensaje = scanner.nextLine();

        Notificacion notificacion = creador.crearNotificacion();
        ServicioNotificaciones servicio = new ServicioNotificaciones(notificacion);

        System.out.println("\n=== ENVÍO DE NOTIFICACIÓN ===");
        servicio.enviarNotificacion(mensaje);

        scanner.close();
    }
}