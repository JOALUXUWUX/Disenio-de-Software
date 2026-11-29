package pagos;
public class OrdenCompra {
    private final double monto;
    private final int metodoPago;

    public OrdenCompra(double monto, int metodoPago) {
        this.monto = monto;
        this.metodoPago = metodoPago;
    }

    public double getMonto() { return monto; }
    public int getMetodoPago() { return metodoPago; }
}