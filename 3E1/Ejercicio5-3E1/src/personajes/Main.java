package personajes;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GENERADOR DE PERSONAJES ===");
        System.out.println("1. Guerrero");
        System.out.println("2. Mago");
        System.out.println("3. Arquero");
        System.out.print("Seleccione una clase: ");

        int opcion = scanner.nextInt();

        CreadorPersonaje creador = FabricaPersonajes.obtenerCreador(opcion);

        if (creador == null) {
            System.out.println("Opción no válida.");
            scanner.close();
            return;
        }

        Personaje personaje = creador.crearPersonaje();
        personaje.mostrarInformacion();

        System.out.println("\n=== PRUEBA DEL ARMA ===");
        personaje.getArma().usar();

        scanner.close();
    }
}