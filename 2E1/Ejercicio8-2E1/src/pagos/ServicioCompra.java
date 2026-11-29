
package pagos;

public class ServicioCompra {
    private final PasarelaPago pasarela;

    public ServicioCompra(PasarelaPago pasarela) {
        if (pasarela == null) {
            throw new IllegalArgumentException("La pasarela no puede ser nula.");
        }
        this.pasarela = pasarela;
    }

    public void comprar(String cliente, double monto) {
        System.out.println("\n=== SERVICIO DE COMPRA ===");
        pasarela.realizarPago(cliente, monto);
    }
}
