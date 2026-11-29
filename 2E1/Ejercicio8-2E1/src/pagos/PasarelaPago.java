
package pagos;

public class PasarelaPago {
    private PasarelaPago() {
        System.out.println("Pasarela de pago inicializada.");
    }

    private static class Instancia {
        private static final PasarelaPago INSTANCE = new PasarelaPago();
    }

    public static PasarelaPago getInstance() {
        return Instancia.INSTANCE;
    }

    public boolean realizarPago(String cliente, double monto) {
        if (cliente == null || cliente.isBlank() || monto <= 0) {
            System.out.println("Error: datos de pago invalidos.");
            return false;
        }

        System.out.println("Procesando pago...");
        System.out.println("Cliente: " + cliente);
        System.out.println("Monto: $" + monto);
        System.out.println("Pago realizado correctamente.");

        return true;
    }
}
