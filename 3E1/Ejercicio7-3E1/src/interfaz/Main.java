package interfaz;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GENERADOR DE INTERFAZ ADAPTATIVA ===");
        System.out.println("1. Escritorio oscuro");
        System.out.println("2. Móvil minimalista");
        System.out.print("Seleccione un estilo visual: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        CreadorInterfaz creador;

        switch (opcion) {
            case 1 -> creador = new CreadorEscritorio();
            case 2 -> creador = new CreadorMovil();
            default -> {
                System.out.println("Estilo no válido.");
                scanner.close();
                return;
            }
        }

        ComponenteUI boton = creador.crearComponente(TipoComponente.BOTON);
        ComponenteUI campoTexto = creador.crearComponente(TipoComponente.CAMPO_TEXTO);

        System.out.println("\n=== INTERFAZ GENERADA ===");
        boton.renderizar();
        campoTexto.renderizar();

        System.out.println("\n=== PRUEBA DE INTERACCIÓN ===");
        System.out.print("Ingrese un texto: ");
        String texto = scanner.nextLine();

        campoTexto.interactuar(texto);
        boton.interactuar("");

        scanner.close();
    }
}