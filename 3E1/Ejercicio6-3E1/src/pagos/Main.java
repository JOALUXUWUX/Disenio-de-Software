package pagos;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE PAGOS ===");
        System.out.print("Ingrese el monto de la compra: $");

        if (!scanner.hasNextDouble()) {
            System.out.println("Error: debe ingresar un monto numérico.");
            scanner.close();
            return;
        }

        double monto = scanner.nextDouble();

        System.out.println("\nSeleccione el método de pago:");
        System.out.println("1. Tarjeta de crédito");
        System.out.println("2. Transferencia bancaria");
        System.out.println("3. Monedero digital");
        System.out.print("Opción: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Error: opción no válida.");
            scanner.close();
            return;
        }

        int opcion = scanner.nextInt();
        OrdenCompra orden = new OrdenCompra(monto, opcion);

        try {
            CreadorPasarela creador = FabricaPagos.obtenerCreador(orden);
            PasarelaPago pasarela = creador.crearPasarela();
            Comprobante comprobante = pasarela.cobrar(orden.getMonto());

            comprobante.mostrar();
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        scanner.close();
    }
}