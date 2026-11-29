
package pagos;

public class ProcesadorPedido {
    private final PasarelaPago pasarela;

    public ProcesadorPedido(PasarelaPago pasarela) {
        if (pasarela == null) {
            throw new IllegalArgumentException("La pasarela no puede ser nula.");
        }
        this.pasarela = pasarela;
    }

    public void procesarPedido(String cliente, double monto) {
        System.out.println("\n=== PROCESAMIENTO DE PEDIDO ===");

        boolean pagoExitoso = pasarela.realizarPago(cliente, monto);

        if (pagoExitoso) {
            System.out.println("Pedido procesado correctamente.");
        } else {
            System.out.println("No se pudo procesar el pedido.");
        }
    }
}
