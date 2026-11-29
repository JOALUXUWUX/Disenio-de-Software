
package reservas;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        GestorReservas gestor = GestorReservas.getInstancia();

        ExecutorService ejecutor = Executors.newFixedThreadPool(30);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch finalizacion = new CountDownLatch(30);

        System.out.println("INICIANDO SIMULACIÓN DE RESERVAS");
        System.out.println("Solicitudes recibidas: 30");
        System.out.println("Capacidad de la sala: 10 lugares\n");

        for (int i = 1; i <= 30; i++) {
            String idSocio = "SOCIO-" + i;

            ejecutor.execute(() -> {
                try {
                    inicio.await();
                    new PuestoAtencion(idSocio).run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Solicitud interrumpida: " + idSocio);
                } finally {
                    finalizacion.countDown();
                }
            });
        }

        // Permite que todas las solicitudes comiencen a competir.
        inicio.countDown();

        try {
            finalizacion.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La simulación fue interrumpida.");
        } finally {
            ejecutor.shutdown();
        }

        try {
            if (!ejecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                ejecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\nRESULTADO DE LA SIMULACIÓN");
        gestor.mostrarEstado();

        System.out.println("PRUEBA DE CANCELACIÓN");
        gestor.cancelarReserva("SOCIO-1");
        gestor.cancelarReserva("SOCIO-99");

        System.out.println("\nESTADO FINAL");
        gestor.mostrarEstado();

        System.out.println("¿Se utiliza una única instancia? "
                + (gestor == GestorReservas.getInstancia()));
    }
}
