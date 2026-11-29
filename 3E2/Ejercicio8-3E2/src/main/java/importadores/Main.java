package importadores;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SelectorCreador selector = new SelectorCreador();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE IMPORTACION DE DATOS =====");
            System.out.println("1. Importar archivo CSV");
            System.out.println("2. Importar archivo XML");
            System.out.println("3. Importar archivo JSON");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un numero valido: ");
                scanner.next();
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 4) {
                System.out.println("Saliendo del sistema...");
                continue;
            }

            String formato = switch (opcion) {
                case 1 -> "CSV";
                case 2 -> "XML";
                case 3 -> "JSON";
                default -> null;
            };

            if (formato == null) {
                System.out.println("Opcion no valida.");
                continue;
            }

            System.out.print("Ingrese la ruta del archivo: ");
            String rutaArchivo = scanner.nextLine().trim();

            try {
                CreadorImportador creador = selector.obtenerCreador(formato);
                creador.procesarImportacion(rutaArchivo);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (opcion != 4);

        scanner.close();
    }
}