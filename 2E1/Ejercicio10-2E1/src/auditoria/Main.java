
package auditoria;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE AUDITORIA DE SEGURIDAD ===");

        AuditorSeguridad auditor = AuditorSeguridad.INSTANCE;

        // Crear operadores.
        Thread operador1 = new Thread(
                new Operador("Juan", "SESION-001")
        );

        Thread operador2 = new Thread(
                new Operador("Maria", "SESION-002")
        );

        Thread operador3 = new Thread(
                new Operador("Carlos", "SESION-003")
        );

        // Iniciar operaciones concurrentes.
        System.out.println("\nIniciando operadores...\n");

        operador1.start();
        operador2.start();
        operador3.start();

        // Esperar la finalizacion de los hilos.
        try {
            operador1.join();
            operador2.join();
            operador3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La ejecucion fue interrumpida.");
            return;
        }

        // Consultar la cantidad de registros.
        System.out.println("\nCantidad total de registros: "
                + auditor.cantidadRegistros());

        // Mostrar la traza completa.
        auditor.mostrarTrazaCompleta();

        System.out.println("\n=== FIN DE LA AUDITORIA ===");
    }
}
