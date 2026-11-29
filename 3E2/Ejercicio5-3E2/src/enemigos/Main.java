package enemigos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== GENERADOR DE ENEMIGOS =====");
            System.out.println("1. Generar Soldado Raso");
            System.out.println("2. Generar Drone de Combate");
            System.out.println("3. Salir");
            System.out.print("Seleccione el tipo de enemigo: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una opcion valida.");
                continue;
            }

            CreadorEnemigo creador = null;

            switch (opcion) {
                case 1:
                    creador = new CreadorSoldado();
                    break;
                case 2:
                    creador = new CreadorDrone();
                    break;
                case 3:
                    System.out.println("Cerrando el generador de enemigos...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            if (creador != null) {
                creador.generarEnemigo();
            }

        } while (opcion != 3);

        scanner.close();
    }
}