package facturas;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== GENERADOR DE FACTURAS =====");
            System.out.println("1. Generar factura PDF");
            System.out.println("2. Generar ticket simplificado");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una opcion valida.");
                continue;
            }

            CreadorComprobante creador = null;

            switch (opcion) {
                case 1:
                    creador = new CreadorFacturaPDF();
                    break;
                case 2:
                    creador = new CreadorTicket();
                    break;
                case 3:
                    System.out.println("Cerrando el generador de facturas...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            if (creador != null) {
                try {
                    System.out.print("Ingrese el nombre del producto: ");
                    String producto = scanner.nextLine();

                    System.out.print("Ingrese la cantidad: ");
                    int cantidad = Integer.parseInt(scanner.nextLine());

                    System.out.print("Ingrese el precio unitario: ");
                    BigDecimal precio = new BigDecimal(
                            scanner.nextLine().replace(",", ".")
                    );

                    System.out.print("Ingrese el porcentaje de impuesto: ");
                    BigDecimal impuesto = new BigDecimal(
                            scanner.nextLine().replace(",", ".")
                    );

                    DatosComprobante datos = new DatosComprobante(
                            producto, cantidad, precio, impuesto
                    );

                    creador.generarComprobante(datos);

                } catch (NumberFormatException e) {
                    System.out.println("Error: ingrese valores numericos validos.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error de validacion: " + e.getMessage());
                }
            }

        } while (opcion != 3);

        scanner.close();
    }
}