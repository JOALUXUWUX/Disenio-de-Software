
package monitoreo;

import java.util.Random;

public class InterceptorRed implements Runnable {

    private final ColectorMetricas colector;
    private final String nombre;
    private final Random random = new Random();

    public InterceptorRed(String nombre) {
        this.colector = ColectorMetricas.getInstance();
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            long latencia = random.nextInt(200) + 1;

            colector.incrementarContador("Solicitudes de red", 1);
            colector.registrarLatencia(nombre, latencia);

            System.out.println(nombre + " registro una solicitud de "
                    + latencia + " ms");

            try {
                Thread.sleep(random.nextInt(100) + 50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
