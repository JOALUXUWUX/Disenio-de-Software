package fiscales;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        RegistroCreadores registro = new RegistroCreadores();
        registro.registrar("ARGENTINA", new CreadorArgentina());
        registro.registrar("CHILE", new CreadorChile());
        registro.registrar("BRASIL", new CreadorBrasil());

        ServicioFiscal servicio = new ServicioFiscal(registro);

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE COMPROBANTES FISCALES =====");
            System.out.println("1. Emitir comprobante para Argentina");
            System.out.println("2. Emitir comprobante para Chile");
            System.out.println("3. Emitir comprobante para Brasil");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                if (opcion >= 1 && opcion <= 3) {
                    String pais = switch (opcion) {
                        case 1 -> "ARGENTINA";
                        case 2 -> "CHILE";
                        default -> "BRASIL";
                    };

                    emitirComprobante(scanner, servicio, pais);
                } else if (opcion != 0) {
                    System.out.println("Opción incorrecta.");
                }

            } catch (NumberFormatException e) {
                opcion = -1;
                System.out.println("Debe ingresar un número válido.");
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
        scanner.close();
    }

    private static void emitirComprobante(
            Scanner scanner, ServicioFiscal servicio, String pais) {

        try {
            System.out.println("\n--- DATOS DEL COMPROBANTE ---");
            System.out.println("País: " + pais);

            System.out.print("Identificación tributaria del emisor: ");
            String idEmisor = scanner.nextLine();

            System.out.print("Nombre del emisor: ");
            String nombreEmisor = scanner.nextLine();

            System.out.print("Identificación tributaria del receptor: ");
            String idReceptor = scanner.nextLine();

            System.out.print("Nombre del receptor: ");
            String nombreReceptor = scanner.nextLine();

            System.out.print("Importe: ");
            BigDecimal importe = new BigDecimal(scanner.nextLine());

            String moneda = switch (pais) {
                case "ARGENTINA" -> "ARS";
                case "CHILE" -> "CLP";
                default -> "BRL";
            };

            System.out.print("Domicilio fiscal: ");
            String domicilio = scanner.nextLine();

            String condicion = "";
            String actividad = "";
            String regimen = "";

            switch (pais) {
                case "ARGENTINA" -> {
                    System.out.print("Condición fiscal: ");
                    condicion = scanner.nextLine();
                }
                case "CHILE" -> {
                    System.out.print("Actividad económica: ");
                    actividad = scanner.nextLine();
                }
                case "BRASIL" -> {
                    System.out.print("Régimen fiscal: ");
                    regimen = scanner.nextLine();
                }
            }

            ContextoFiscal contexto = new ContextoFiscal(
                    pais,
                    idEmisor,
                    nombreEmisor,
                    idReceptor,
                    nombreReceptor,
                    importe,
                    moneda,
                    domicilio,
                    condicion,
                    actividad,
                    regimen
            );

            ComprobanteFiscal comprobante = servicio.emitir(contexto);

            System.out.println("\nComprobante generado correctamente.");
            comprobante.mostrar();

        } catch (NumberFormatException e) {
            System.out.println("Error: el importe debe ser un número válido.");
        } catch (ExcepcionFiscal e) {
            System.out.println("Error fiscal: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error en los datos: " + e.getMessage());
        }
    }
}