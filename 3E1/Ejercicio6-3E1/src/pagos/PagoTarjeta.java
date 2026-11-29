package pagos;
public class PagoTarjeta implements PasarelaPago {
    private static final double COMISION = 0.05;

    @Override
    public Comprobante cobrar(double monto) {
        double comision = monto * COMISION;
        System.out.println("\nProcesando pago con tarjeta de crédito...");
        return new Comprobante("Tarjeta de crédito", monto, comision);
    }
}