package sensores;

import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        RegistroFactorias registro = new RegistroFactorias();

        registro.registrar("MODBUS", new CreadorModBus());
        registro.registrar("I2C", new CreadorI2C());
        registro.registrar("SPI", new CreadorSPI());

        GestorSensores gestor = new GestorSensores(registro);

        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n===== GESTOR DE SENSORES IoT =====");
            System.out.println("1. Registrar sensor");
            System.out.println("2. Leer sensor");
            System.out.println("3. Consultar estado");
            System.out.println("4. Mostrar métricas");
            System.out.println("5. Mostrar protocolos");
            System.out.println("6. Registrar nueva factoría SPI de ejemplo");
            System.out.println("7. Cerrar todos los sensores");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            try {
                switch (opcion) {
                    case "1" -> registrarSensor(scanner, gestor);
                    case "2" -> leerSensor(scanner, gestor);
                    case "3" -> consultarEstado(scanner, gestor);
                    case "4" -> gestor.mostrarMetricas();
                    case "5" -> registro.mostrarProtocolos();
                    case "6" -> {
                        registro.registrar("SPI", new CreadorSPI());
                        System.out.println("Factoría SPI registrada o actualizada.");
                    }
                    case "7" -> gestor.cerrarTodos();
                    case "0" -> ejecutando = false;
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Error de inicialización o lectura: " + e.getMessage());
            }
        }

        gestor.cerrarTodos();
        scanner.close();
        System.out.println("Aplicación finalizada.");
    }

    private static void registrarSensor(Scanner scanner, GestorSensores gestor)
            throws IOException {
        System.out.print("Identificador del sensor: ");
        String id = scanner.nextLine();

        System.out.print("Protocolo (MODBUS, I2C, SPI): ");
        String protocolo = scanner.nextLine().toUpperCase();

        System.out.print("Dirección o Chip Select: ");
        int direccion = Integer.parseInt(scanner.nextLine());

        Map<String, Integer> parametros;

        switch (protocolo) {
            case "MODBUS" -> {
                System.out.print("Velocidad (9600 a 115200): ");
                int velocidad = Integer.parseInt(scanner.nextLine());
                parametros = Map.of("baudRate", velocidad);
            }
            case "I2C" -> {
                System.out.print("Frecuencia (100000, 400000 o 1000000): ");
                int frecuencia = Integer.parseInt(scanner.nextLine());
                parametros = Map.of("frecuencia", frecuencia);
            }
            case "SPI" -> {
                System.out.print("Frecuencia (1000 a 50000000): ");
                int frecuencia = Integer.parseInt(scanner.nextLine());

                System.out.print("Modo SPI (0 a 3): ");
                int modo = Integer.parseInt(scanner.nextLine());

                parametros = Map.of("frecuencia", frecuencia, "modo", modo);
            }
            default -> throw new IllegalArgumentException("Protocolo no reconocido.");
        }

        System.out.print("¿Simular fallo de inicialización? (1 = Sí, 0 = No): ");
        int fallo = Integer.parseInt(scanner.nextLine());

        if (fallo != 0 && fallo != 1) {
            throw new IllegalArgumentException("Debe ingresar 0 o 1.");
        }

        Map<String, Integer> parametrosCompletos =
                new java.util.HashMap<>(parametros);
        parametrosCompletos.put("simularFallo", fallo);

        ConfiguracionSensor configuracion = new ConfiguracionSensor(
                id, protocolo, direccion, parametrosCompletos
        );

        gestor.registrarSensor(configuracion);
    }

    private static void leerSensor(Scanner scanner, GestorSensores gestor)
            throws IOException {
        System.out.print("Identificador del sensor: ");
        String id = scanner.nextLine();

        double dato = gestor.leerSensor(id);

        System.out.printf("Lectura del sensor %s: %.2f °C%n", id, dato);
    }

    private static void consultarEstado(Scanner scanner, GestorSensores gestor) {
        System.out.print("Identificador del sensor: ");
        String id = scanner.nextLine();

        System.out.println("Estado: " + gestor.consultarEstado(id));
    }
}