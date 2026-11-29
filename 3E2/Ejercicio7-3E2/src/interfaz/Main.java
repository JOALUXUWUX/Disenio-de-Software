package interfaz;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CreadorInterfaz creador = null;

        int opcion;

        do {
            System.out.println("\n===== GENERADOR DE INTERFAZ GRAFICA =====");
            System.out.println("1. Interfaz de escritorio");
            System.out.println("2. Interfaz movil");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un numero valido: ");
                scanner.next();
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    creador = new CreadorEscritorio();
                    break;
                case 2:
                    creador = new CreadorMovil();
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    continue;
                default:
                    System.out.println("Opcion no valida.");
                    continue;
            }

            creador.mostrarInterfaz();

            System.out.print("\nIngrese un texto para la etiqueta: ");
            String texto = scanner.nextLine();

            Etiqueta etiqueta = creador.obtenerEtiqueta();
            etiqueta.setTexto(texto);

            System.out.println("\n--- ETIQUETA PERSONALIZADA ---");
            etiqueta.renderizar();

            Boton boton = creador.obtenerBoton();

            System.out.println("\nPresione Enter para simular una interaccion...");
            scanner.nextLine();

            boton.hacerClic();

        } while (opcion != 3);

        scanner.close();
    }
}