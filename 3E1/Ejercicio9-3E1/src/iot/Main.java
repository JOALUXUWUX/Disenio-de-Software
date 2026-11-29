package iot;

import java.util.Scanner;
import java.util.concurrent.CompletionException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        RegistroFactorias registro = new RegistroFactorias();
        GestorMetricas metricas = new GestorMetricas();

        registro.registrar("MQTT", new CreadorMQTT());
        registro.registrar("HTTP", new CreadorHTTP());
        registro.registrar("COAP", new CreadorCoAP());

        try (GestorConexiones gestor = new GestorConexiones(registro, metricas)) {
            boolean continuar = true;

            while (continuar) {
                System.out.println("\n===== GESTOR DE CONECTORES IoT =====");
                System.out.println("1. Crear conexión");
                System.out.println("2. Mostrar conexiones");
                System.out.println("3. Reconectar protocolo");
                System.out.println("4. Desconectar protocolo");
                System.out.println("5. Mostrar métricas");
                System.out.println("6. Registrar nueva factoría");
                System.out.println("7. Salir");
                System.out.print("Seleccione una opción: ");

                String opcion = scanner.nextLine();

                try {
                    switch (opcion) {
                        case "1" -> {
                            System.out.println("\nProtocolos disponibles: MQTT, HTTP, COAP");
                            System.out.print("Ingrese el protocolo: ");
                            String protocolo = scanner.nextLine().trim().toUpperCase();

                            ConfiguracionIoT configuracion = solicitarConfiguracion(scanner, protocolo);

                            ConectorIoT conector = gestor.crearConexionAsync(protocolo, configuracion).join();

                            System.out.println("Conexión registrada: " + conector.getProtocolo());
                        }

                        case "2" -> gestor.mostrarConexiones();

                        case "3" -> {
                            System.out.print("Ingrese el protocolo que desea reconectar: ");
                            String protocolo = scanner.nextLine().trim().toUpperCase();

                            ConfiguracionIoT configuracion = solicitarConfiguracion(scanner, protocolo);
                            gestor.reconectarAsync(protocolo, configuracion).join();

                            System.out.println("Reconexión completada.");
                        }

                        case "4" -> {
                            System.out.print("Ingrese el protocolo que desea desconectar: ");
                            String protocolo = scanner.nextLine().trim().toUpperCase();
                            gestor.desconectar(protocolo);
                        }

                        case "5" -> metricas.mostrarMetricas();

                        case "6" -> {
                            System.out.println("1. MQTT");
                            System.out.println("2. HTTP");
                            System.out.println("3. COAP");
                            System.out.print("Seleccione la factoría que desea registrar: ");

                            String seleccion = scanner.nextLine();

                            CreadorConector creador = switch (seleccion) {
                                case "1" -> new CreadorMQTT();
                                case "2" -> new CreadorHTTP();
                                case "3" -> new CreadorCoAP();
                                default -> throw new IllegalArgumentException("Opción inválida.");
                            };

                            System.out.print("Ingrese el nombre del protocolo: ");
                            String protocolo = scanner.nextLine().trim().toUpperCase();

                            registro.registrar(protocolo, creador);
                        }

                        case "7" -> {
                            continuar = false;
                            System.out.println("Cerrando el sistema...");
                        }

                        default -> System.out.println("Opción inválida.");
                    }
                } catch (CompletionException e) {
                    System.out.println("Error: " + e.getCause().getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Ocurrió un error: " + e.getMessage());
                }
            }
        }

        scanner.close();
    }

    private static ConfiguracionIoT solicitarConfiguracion(Scanner scanner, String protocolo) {
        String esquema = switch (protocolo) {
            case "MQTT" -> "mqtts";
            case "HTTP" -> "https";
            case "COAP" -> "coaps";
            default -> "https";
        };

        System.out.print("Ingrese el servidor (ejemplo: " + esquema + "://servidor.com:8883): ");
        String direccion = scanner.nextLine();

        System.out.print("Ingrese el usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese la contraseña: ");
        String contrasena = scanner.nextLine();

        System.out.print("¿Utilizar conexión segura? (s/n): ");
        boolean segura = scanner.nextLine().trim().equalsIgnoreCase("s");

        return new ConfiguracionIoT(direccion, usuario, contrasena, segura);
    }
}