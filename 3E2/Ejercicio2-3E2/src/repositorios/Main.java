package repositorios;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== GESTOR DE REPOSITORIOS DE ARCHIVOS =====");
            System.out.println("1. Almacenamiento local");
            System.out.println("2. Almacenamiento en la nube");
            System.out.println("3. Salir");
            System.out.print("Seleccione el tipo de almacenamiento: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: debe ingresar un número.");
                scanner.nextLine();
                continue;
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            CreadorAlmacenamiento creador = null;

            switch (opcion) {
                case 1:
                    creador = new CreadorLocal("C:/ArchivosMultimedia");
                    break;
                case 2:
                    creador = new CreadorNube("NubeUniversitaria");
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }

            if (creador != null) {
                Almacenamiento almacenamiento = creador.crearAlmacenamiento();
                GestorArchivos gestor = new GestorArchivos(almacenamiento);

                int operacion = 0;

                do {
                    System.out.println("\n===== OPERACIONES DE ARCHIVOS =====");
                    System.out.println("1. Guardar archivo");
                    System.out.println("2. Recuperar archivo");
                    System.out.println("3. Volver al menú principal");
                    System.out.print("Seleccione una operación: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Error: debe ingresar un número.");
                        scanner.nextLine();
                        continue;
                    }

                    operacion = scanner.nextInt();
                    scanner.nextLine();

                    switch (operacion) {
                        case 1:
                            System.out.print("Nombre del archivo: ");
                            String nombre = scanner.nextLine();

                            System.out.print("Contenido del archivo: ");
                            String contenido = scanner.nextLine();

                            gestor.guardarArchivo(nombre, contenido);
                            break;

                        case 2:
                            System.out.print("Nombre del archivo a recuperar: ");
                            String archivo = scanner.nextLine();

                            gestor.recuperarArchivo(archivo);
                            break;

                        case 3:
                            System.out.println("Volviendo al menú principal...");
                            break;

                        default:
                            System.out.println("Opción inválida.");
                            break;
                    }

                } while (operacion != 3);
            }

        } while (opcion != 3);

        scanner.close();
    }
}