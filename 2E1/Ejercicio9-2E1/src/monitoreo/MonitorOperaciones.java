
package monitoreo;

import java.util.Random;

public class MonitorOperaciones implements Runnable {

    private final ColectorMetricas colector;
    private final String nombre;
    private final Random random = new Random();

    public MonitorOperaciones(String nombre) {
        this.colector = ColectorMetricas.getInstance();
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            colector.incrementarContador(nombre, 1);

            System.out.println(nombre + " registro una operacion.");

            try {
                Thread.sleep(random.nextInt(100) + 50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
