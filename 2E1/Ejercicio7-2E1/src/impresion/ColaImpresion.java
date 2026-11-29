
package impresion;

import java.util.LinkedList;
import java.util.Queue;

public class ColaImpresion {
    private final Queue<Documento> documentos;

    private ColaImpresion() {
        documentos = new LinkedList<>();
        System.out.println("Sistema de impresion inicializado.");
    }

    private static class Instancia {
        private static final ColaImpresion INSTANCE = new ColaImpresion();
    }

    public static ColaImpresion getInstance() {
        return Instancia.INSTANCE;
    }

    public synchronized void encolarDocumento(Documento documento) {
        if (documento == null || documento.getNombreArchivo() == null
                || documento.getNombreArchivo().isBlank()
                || documento.getAutor() == null
                || documento.getAutor().isBlank()) {
            System.out.println("Error: documento o datos invalidos.");
            return;
        }

        documentos.offer(documento);
        System.out.println("Documento agregado a la cola: " + documento);
    }

    public synchronized void procesarDocumentos() {
        while (!documentos.isEmpty()) {
            Documento documento = documentos.poll();

            System.out.println("\nImprimiendo documento...");
            System.out.println(documento);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Impresion interrumpida.");
                documentos.add(documento);
                return;
            }

            System.out.println("Documento impreso correctamente.");
        }

        System.out.println("\nNo hay mas documentos pendientes.");
    }

    public synchronized int cantidadPendiente() {
        return documentos.size();
    }
}
