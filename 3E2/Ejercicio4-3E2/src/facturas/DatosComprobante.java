package facturas;

import java.math.BigDecimal;

public class DatosComprobante {

    private final String producto;
    private final int cantidad;
    private final BigDecimal precioUnitario;
    private final BigDecimal porcentajeImpuesto;

    public DatosComprobante(String producto, int cantidad,
                            BigDecimal precioUnitario,
                            BigDecimal porcentajeImpuesto) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.porcentajeImpuesto = porcentajeImpuesto;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getPorcentajeImpuesto() {
        return porcentajeImpuesto;
    }
}