package reportes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<RegistroFinanciero> registros = new ArrayList<>();

        System.out.println("=== EXPORTADOR DE REPORTES FINANCIEROS ===");

        System.out.print("Ingrese la cantidad de registros: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        if (cantidad <= 0) {
            System.out.println("Debe ingresar al menos un registro.");
            scanner.close();
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nRegistro " + (i + 1));

            System.out.print("Concepto: ");
            String concepto = scanner.nextLine();

            System.out.print("Categoría: ");
            String categoria = scanner.nextLine();

            System.out.print("Monto: ");
            double monto = scanner.nextDouble();
            scanner.nextLine();

            registros.add(new RegistroFinanciero(concepto, categoria, monto));
        }

        System.out.println("\nSeleccione el formato de exportación:");
        System.out.println("1. PDF");
        System.out.println("2. CSV");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();

        CreadorExportador creador;

        switch (opcion) {
            case 1:
                creador = new CreadorPDF();
                break;
            case 2:
                creador = new CreadorCSV();
                break;
            default:
                System.out.println("Formato no válido.");
                scanner.close();
                return;
        }

        creador.generarReporte(registros);
        scanner.close();
    }
}