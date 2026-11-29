package titulos;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        RegistroCreadores registro = new RegistroCreadores();
        registro.registrar("ARG", new CreadorArgentina());
        registro.registrar("CHL", new CreadorChile());

        ServicioFirmaDigital servicioFirma = new ServicioFirmaDigital();

        GestorEmision gestor = new GestorEmision(
                registro,
                new ValidadorIdentidad(),
                new ValidadorLegal(),
                new CodigoNotarial(),
                servicioFirma
        );

        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n===== SISTEMA DE TÍTULOS DE PROPIEDAD =====");
            System.out.println("1. Emitir título de propiedad");
            System.out.println("2. Consultar estado de solicitud");
            System.out.println("3. Verificar integridad de un título");
            System.out.println("4. Mostrar jurisdicciones disponibles");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            try {
                switch (opcion) {
                    case "1" -> emitirTitulo(scanner, gestor);
                    case "2" -> consultarEstado(scanner, gestor);
                    case "3" -> verificarTitulo(scanner, gestor);
                    case "4" -> registro.mostrarJurisdicciones();
                    case "0" -> ejecutando = false;
                    default -> System.out.println("Opción no válida.");
                }

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Solicitud rechazada: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Sistema finalizado.");
    }

    private static void emitirTitulo(Scanner scanner, GestorEmision gestor) {
        System.out.println("\n--- NUEVA SOLICITUD ---");
        System.out.println("1. Argentina");
        System.out.println("2. Chile");
        System.out.print("Seleccione la jurisdicción: ");

        String opcion = scanner.nextLine();

        String jurisdiccion = switch (opcion) {
            case "1" -> "ARG";
            case "2" -> "CHL";
            default -> throw new IllegalArgumentException(
                    "Jurisdicción no válida."
            );
        };

        System.out.print("ID de solicitud: ");
        String id = scanner.nextLine();

        System.out.print("Nombre ficticio del titular: ");
        String titular = scanner.nextLine();

        System.out.print("Identificación ficticia (6 a 15 caracteres): ");
        String identificacion = scanner.nextLine();

        System.out.print("Descripción de la propiedad: ");
        String propiedad = scanner.nextLine();

        System.out.print("Ubicación de la propiedad: ");
        String ubicacion = scanner.nextLine();

        Map<String, String> datosLegales = new HashMap<>();

        if (jurisdiccion.equals("ARG")) {
            System.out.print("Matrícula registral: ");
            datosLegales.put("matricula", scanner.nextLine());

            System.out.print("Partida inmobiliaria: ");
            datosLegales.put("partida", scanner.nextLine());

            System.out.print("Escribano de referencia: ");
            datosLegales.put("escribano", scanner.nextLine());

        } else {
            System.out.print("Rol de propiedad: ");
            datosLegales.put("rolPropiedad", scanner.nextLine());

            System.out.print("Comuna: ");
            datosLegales.put("comuna", scanner.nextLine());

            System.out.print("Notario de referencia: ");
            datosLegales.put("notario", scanner.nextLine());
        }

        SolicitudTitulo solicitud = new SolicitudTitulo(
                id,
                titular,
                identificacion,
                propiedad,
                ubicacion,
                jurisdiccion,
                datosLegales
        );

        TituloPropiedad titulo = gestor.emitir(solicitud);

        titulo.mostrarDocumento();

        System.out.println(
                "Verificación inicial: "
                        + (gestor.verificarTitulo(id) ? "CORRECTA" : "FALLIDA")
        );

        System.out.println("Estado de emisión: " + gestor.consultarEstado(id));
    }

    private static void consultarEstado(Scanner scanner, GestorEmision gestor) {
        System.out.print("ID de solicitud: ");
        String id = scanner.nextLine();

        System.out.println("Estado: " + gestor.consultarEstado(id));
    }

    private static void verificarTitulo(Scanner scanner, GestorEmision gestor) {
        System.out.print("ID de solicitud: ");
        String id = scanner.nextLine();

        boolean valido = gestor.verificarTitulo(id);

        if (valido) {
            System.out.println("La integridad y firma del documento son correctas.");
        } else {
            System.out.println("La verificación del documento ha fallado.");
        }
    }
}