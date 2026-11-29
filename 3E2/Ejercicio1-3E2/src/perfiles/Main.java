package perfiles;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== GENERADOR DE PERFILES =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar docente");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: debe ingresar un número.");
                scanner.nextLine();
                continue;
            }

            opcion = scanner.nextInt();

            CreadorPerfil creador = null;

            switch (opcion) {
                case 1:
                    creador = new CreadorEstudiante();
                    break;
                case 2:
                    creador = new CreadorDocente();
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }

            if (creador != null) {
                creador.registrarUsuario();
            }

        } while (opcion != 3);

        scanner.close();
    }
}