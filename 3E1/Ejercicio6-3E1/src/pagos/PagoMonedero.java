package pagos;
public class PagoMonedero implements PasarelaPago {
    private static final double COMISION = 0.02;

    @Override
    public Comprobante cobrar(double monto) {
        double comision = monto * COMISION;
        System.out.println("\nProcesando pago con monedero digital...");
        return new Comprobante("Monedero digital", monto, comision);
    }
}