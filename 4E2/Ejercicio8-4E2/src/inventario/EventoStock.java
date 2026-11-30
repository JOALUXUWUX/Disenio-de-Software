package inventario;

import java.time.LocalDateTime;

public record EventoStock(
        String nombreProducto,
        int stockAnterior,
        int stockNuevo,
        int cantidadModificada,
        String tipoOperacion,
        LocalDateTime fecha
) {
    public EventoStock {
        if (nombreProducto == null || nombreProducto.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (tipoOperacion == null || tipoOperacion.isBlank()) {
            throw new IllegalArgumentException("El tipo de operación es obligatorio.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
    }

    @Override
    public String toString() {
        return "Producto: " + nombreProducto +
                " | Operación: " + tipoOperacion +
                " | Stock anterior: " + stockAnterior +
                " | Stock nuevo: " + stockNuevo +
                " | Cantidad modificada: " + cantidadModificada +
                " | Fecha: " + fecha;
    }
}