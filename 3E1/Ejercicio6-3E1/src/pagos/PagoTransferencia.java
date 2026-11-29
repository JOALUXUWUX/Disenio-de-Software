package pagos;
public class PagoTransferencia implements PasarelaPago {
    @Override
    public Comprobante cobrar(double monto) {
        System.out.println("\nProcesando transferencia bancaria...");
        return new Comprobante("Transferencia bancaria", monto, 0);
    }
}