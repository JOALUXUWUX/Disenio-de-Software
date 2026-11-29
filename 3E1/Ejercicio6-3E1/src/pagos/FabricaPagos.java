package pagos;
public class FabricaPagos {
    public static CreadorPasarela obtenerCreador(OrdenCompra orden) {
        if (orden == null || !Double.isFinite(orden.getMonto()) || orden.getMonto() <= 0) {
            throw new IllegalArgumentException("El monto de la compra no es válido.");
        }

        double monto = orden.getMonto();

        return switch (orden.getMetodoPago()) {
            case 1 -> {
                if (monto < 1000) {
                    throw new IllegalArgumentException("La tarjeta requiere un pago mínimo de $1000.");
                }
                yield new CreadorTarjeta();
            }
            case 2 -> {
                if (monto < 5000) {
                    throw new IllegalArgumentException("La transferencia requiere un pago mínimo de $5000.");
                }
                yield new CreadorTransferencia();
            }
            case 3 -> {
                if (monto < 500) {
                    throw new IllegalArgumentException("El monedero digital requiere un pago mínimo de $500.");
                }
                yield new CreadorMonedero();
            }
            default -> throw new IllegalArgumentException("Método de pago no válido.");
        };
    }
}