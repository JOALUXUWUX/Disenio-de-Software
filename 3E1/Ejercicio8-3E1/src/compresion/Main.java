package compresion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GESTOR DE COMPRESIÓN DE ARCHIVOS ===");
        System.out.print("Ingrese el nombre del archivo: ");
        String archivo = scanner.nextLine();

        if (archivo.isBlank()) {
            System.out.println("El nombre del archivo no puede estar vacío.");
            scanner.close();
            return;
        }

        System.out.println("\nSeleccione el formato de compresión:");
        System.out.println("1. ZIP");
        System.out.println("2. TAR");
        System.out.println("3. GZ");
        System.out.print("Opción: ");

        String opcion = scanner.nextLine();

        String formato = switch (opcion) {
            case "1" -> "ZIP";
            case "2" -> "TAR";
            case "3" -> "GZ";
            default -> null;
        };

        try {
            if (formato == null) {
                throw new IllegalArgumentException("Opción no válida.");
            }

            CreadorCompresor creador = SelectorCompresor.obtenerCreador(formato);
            ServicioCompresion servicio = new ServicioCompresion(creador);

            System.out.println("\n=== PROCESO DE COMPRESIÓN ===");
            servicio.comprimirArchivo(archivo);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}