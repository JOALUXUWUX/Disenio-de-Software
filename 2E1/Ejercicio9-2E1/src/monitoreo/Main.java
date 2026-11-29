
package monitoreo;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE MONITOREO DE METRICAS ===");

        ColectorMetricas colector = ColectorMetricas.getInstance();

        // Crear componentes de monitoreo.
        Thread interceptor1 = new Thread(
                new InterceptorRed("Interceptor API")
        );

        Thread interceptor2 = new Thread(
                new InterceptorRed("Interceptor Web")
        );

        Thread monitor1 = new Thread(
                new MonitorOperaciones("Operaciones de usuarios")
        );

        Thread monitor2 = new Thread(
                new MonitorOperaciones("Operaciones de base de datos")
        );

        // Iniciar los hilos.
        System.out.println("\nIniciando componentes...\n");

        interceptor1.start();
        interceptor2.start();
        monitor1.start();
        monitor2.start();

        // Esperar a que finalicen.
        try {
            interceptor1.join();
            interceptor2.join();
            monitor1.join();
            monitor2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La ejecucion fue interrumpida.");
            return;
        }

        // Exportar las métricas acumuladas.
        System.out.println(colector.exportarResumen());

        System.out.println("=== FIN DEL MONITOREO ===");
    }
}
