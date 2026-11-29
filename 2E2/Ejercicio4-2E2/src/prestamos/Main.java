
package prestamos;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ADMINISTRADOR DE PRESTAMOS DE BIBLIOTECA ===");

        Mostrador mostrador1 = new Mostrador("Mostrador 1");
        Mostrador mostrador2 = new Mostrador("Mostrador 2");

        System.out.println("\n--- REGISTRANDO PRESTAMO ---");

        mostrador1.prestarEjemplar("E001", "Juan Perez");

        System.out.println("\n--- INTENTO DE PRESTAMO DUPLICADO ---");

        mostrador2.prestarEjemplar("E001", "Maria Gomez");

        System.out.println("\n--- CONSULTANDO PRESTAMOS DE JUAN ---");

        mostrador2.consultarPrestamosSocio("Juan Perez");

        System.out.println("\n--- REGISTRANDO DEVOLUCION ---");

        mostrador1.devolverEjemplar("E001");

        System.out.println("\n--- INTENTO DE DEVOLUCION INEXISTENTE ---");

        mostrador2.devolverEjemplar("E001");

        System.out.println("\n--- NUEVO PRESTAMO DEL MISMO EJEMPLAR ---");

        mostrador2.prestarEjemplar("E001", "Maria Gomez");

        System.out.println("\n--- CONSULTA FINAL ---");

        mostrador1.mostrarTodosLosPrestamos();

        System.out.println("\n--- COMPROBACION SINGLETON ---");

        boolean mismaInstancia =
                AdministradorPrestamos.getInstancia() ==
                        AdministradorPrestamos.getInstancia();

        System.out.println("¿Se utiliza el mismo administrador? " + mismaInstancia);

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
