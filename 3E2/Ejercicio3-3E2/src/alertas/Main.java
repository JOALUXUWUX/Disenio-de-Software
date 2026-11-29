package alertas;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== SISTEMA DE ALERTAS =====");
            System.out.println("1. Enviar alerta por consola");
            System.out.println("2. Enviar alerta a archivo");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            String entrada = scanner.nextLine();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una opcion valida.");
                continue;
            }

            CreadorAlerta creador = null;

            switch (opcion) {
                case 1:
                    creador = new CreadorAlertaConsola();
                    break;
                case 2:
                    creador = new CreadorAlertaArchivo();
                    break;
                case 3:
                    System.out.println("Cerrando el sistema de alertas...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            if (creador != null) {
                System.out.print("Ingrese el mensaje de alerta: ");
                String mensaje = scanner.nextLine();

                if (mensaje.isBlank()) {
                    System.out.println("El mensaje no puede estar vacio.");
                } else {
                    creador.notificar(mensaje);
                }
            }

        } while (opcion != 3);

        scanner.close();
    }
}