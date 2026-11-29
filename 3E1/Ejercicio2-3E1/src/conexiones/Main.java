package conexiones;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CreadorConexion creador = null;

        System.out.println("=== GESTOR DE CONEXIONES A BASES DE DATOS ===");
        System.out.println("1. SQLite");
        System.out.println("2. PostgreSQL");
        System.out.print("Seleccione un motor: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el nombre de la base de datos: ");
                String nombreBD = scanner.nextLine();
                creador = new CreadorSQLite(nombreBD);
                break;

            case 2:
                System.out.print("Ingrese el servidor: ");
                String servidor = scanner.nextLine();

                System.out.print("Ingrese el nombre de la base de datos: ");
                String baseDatos = scanner.nextLine();

                creador = new CreadorPostgreSQL(servidor, baseDatos);
                break;

            default:
                System.out.println("Opción no válida.");
                scanner.close();
                return;
        }

        ConexionBD conexion = creador.crearConexion();

        GestorBaseDatos gestor = new GestorBaseDatos(conexion);
        System.out.println("\n=== PRUEBA DE CONEXIÓN ===");
        gestor.probarConexion();

        scanner.close();
    }
}