
package impresion;

public class Main {
    public static void main(String[] args) {
        ColaImpresion impresora1 = ColaImpresion.getInstance();
        ColaImpresion impresora2 = ColaImpresion.getInstance();

        System.out.println("=== COLA DE IMPRESION CENTRALIZADA ===");

        System.out.println("¿Ambas terminales utilizan la misma impresora? "
                + (impresora1 == impresora2));

        System.out.println("\n--- ENVIO DE DOCUMENTOS ---");

        Thread terminal1 = new Thread(() -> {
            impresora1.encolarDocumento(
                    new Documento("Informe.pdf", "Juan"));
            impresora1.encolarDocumento(
                    new Documento("Factura.docx", "Maria"));
        });

        Thread terminal2 = new Thread(() -> {
            impresora2.encolarDocumento(
                    new Documento("Presentacion.pptx", "Carlos"));
            impresora2.encolarDocumento(
                    new Documento("Presupuesto.xlsx", "Ana"));
        });

        Thread terminal3 = new Thread(() -> {
            impresora1.encolarDocumento(
                    new Documento("Contrato.pdf", "Pedro"));
        });

        terminal1.start();
        terminal2.start();
        terminal3.start();

        try {
            terminal1.join();
            terminal2.join();
            terminal3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Envio de documentos interrumpido.");
            return;
        }

        System.out.println("\nDocumentos pendientes: "
                + impresora1.cantidadPendiente());

        System.out.println("\n--- PROCESAMIENTO DE DOCUMENTOS ---");
        impresora1.procesarDocumentos();

        System.out.println("\nDocumentos pendientes al finalizar: "
                + impresora2.cantidadPendiente());

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}
