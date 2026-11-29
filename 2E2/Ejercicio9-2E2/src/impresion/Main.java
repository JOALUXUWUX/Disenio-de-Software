package impresion;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestorImpresion gestor = GestorImpresion.getInstancia();

        ExecutorService ejecutor = Executors.newFixedThreadPool(10);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch finalEnvios = new CountDownLatch(10);

        Thread impresora = new Thread(gestor::procesarDocumentos);
        impresora.start();

        String[] sectores = {
                "Recepción", "Facturación", "Archivo",
                "Recepción", "Facturación", "Archivo",
                "Recepción", "Facturación", "Archivo",
                "Recepción"
        };

        System.out.println("Iniciando envío de documentos desde 10 hilos...\n");

        for (int i = 0; i < 10; i++) {
            final int indice = i;

            ejecutor.execute(() -> {
                try {
                    inicio.await();
                    new SectorHospital(sectores[indice], (indice * 3) + 1).run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    finalEnvios.countDown();
                }
            });
        }

        inicio.countDown();
        finalEnvios.await();

        ejecutor.shutdown();
        ejecutor.awaitTermination(5, TimeUnit.SECONDS);

        gestor.finalizarEnvios();
        impresora.join();

        System.out.println("\n¿Todos utilizan el mismo Singleton? " +
                (gestor == GestorImpresion.getInstancia()));

        System.out.println("Documentos procesados: " +
                gestor.getCantidadProcesados());

        gestor.mostrarInforme();

        if (gestor.getCantidadProcesados() == 30) {
            System.out.println("\nPRUEBA EXITOSA: Los 30 documentos fueron procesados.");
        } else {
            System.out.println("\nERROR: No se procesaron todos los documentos.");
        }
    }
}