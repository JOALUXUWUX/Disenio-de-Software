package facturas;

import java.math.BigDecimal;

public abstract class CreadorComprobante {

    protected abstract GeneradorComprobante crearGenerador();

    public final void generarComprobante(DatosComprobante datos) {
        validarDatos(datos);

        GeneradorComprobante generador = crearGenerador();
        generador.generar(datos);
    }

    private void validarDatos(DatosComprobante datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos no pueden ser nulos.");
        }

        if (datos.getProducto() == null || datos.getProducto().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }

        if (datos.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        BigDecimal precio = datos.getPrecioUnitario();
        BigDecimal impuesto = datos.getPorcentajeImpuesto();

        if (precio == null || precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo ni nulo.");
        }

        if (impuesto == null
                || impuesto.compareTo(BigDecimal.ZERO) < 0
                || impuesto.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                    "El impuesto debe estar entre 0 y 100."
            );
        }
    }
}