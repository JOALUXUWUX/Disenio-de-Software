package precios;

import java.math.BigDecimal;

public record CambioPrecio(
        String idProducto,
        String nombreProducto,
        BigDecimal precioAnterior,
        BigDecimal precioNuevo,
        BigDecimal porcentajeRebaja
) {
    public CambioPrecio {
        if (idProducto == null || nombreProducto == null ||
                precioAnterior == null || precioNuevo == null ||
                porcentajeRebaja == null) {
            throw new IllegalArgumentException("Los datos del cambio no pueden ser nulos.");
        }
    }

    @Override
    public String toString() {
        return "Producto: " + nombreProducto +
                " | Precio anterior: $" + precioAnterior +
                " | Precio nuevo: $" + precioNuevo +
                " | Descuento: " + porcentajeRebaja + "%";
    }
}