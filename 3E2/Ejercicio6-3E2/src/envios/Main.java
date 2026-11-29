package envios;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     GESTOR DE ENVIOS LOGISTICOS");
        System.out.println("==================================");

        try {
            System.out.print("Ingrese el peso del pedido (kg): ");
            double peso = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese la distancia del destino (km): ");
            double distancia = Double.parseDouble(scanner.nextLine());

            System.out.println("\nZonas disponibles:");
            System.out.println("1. Urbana");
            System.out.println("2. Suburbana");
            System.out.println("3. Rural");
            System.out.print("Seleccione la zona: ");

            int opcionZona = Integer.parseInt(scanner.nextLine());

            String zona = switch (opcionZona) {
                case 1 -> "urbana";
                case 2 -> "suburbana";
                case 3 -> "rural";
                default -> throw new IllegalArgumentException("Zona no válida.");
            };

            System.out.print("¿Existe una sucursal disponible? (s/n): ");
            boolean sucursalDisponible = scanner.nextLine().trim().equalsIgnoreCase("s");

            DatosEnvio datos = new DatosEnvio(peso, distancia, zona, sucursalDisponible);

            System.out.println("\nMétodos de envío:");
            System.out.println("1. Correo Postal Tradicional");
            System.out.println("2. Envío Expreso Privado");
            System.out.println("3. Retiro en Sucursal");
            System.out.print("Seleccione el método de envío: ");

            int opcionEnvio = Integer.parseInt(scanner.nextLine());

            CreadorEnvio creador = switch (opcionEnvio) {
                case 1 -> new CreadorCorreo();
                case 2 -> new CreadorExpreso();
                case 3 -> new CreadorRetiro();
                default -> throw new IllegalArgumentException("Método de envío no válido.");
            };

            ResultadoEnvio resultado = creador.procesarEnvio(datos);

            System.out.println("\n========== RESULTADO ==========");
            resultado.mostrarResultado();
            System.out.println("===============================");

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un número válido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}