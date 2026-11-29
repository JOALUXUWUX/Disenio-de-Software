
package insumos;

import java.time.LocalDateTime;

public final class Movimiento {
    public enum TipoMovimiento {
        ENTRADA,
        SALIDA
    }

    private final String codigoInsumo;
    private final TipoMovimiento tipo;
    private final int cantidad;
    private final String sector;
    private final LocalDateTime fecha;

    public Movimiento(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector) {
        this.codigoInsumo = codigoInsumo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = LocalDateTime.now();
    }

    public String getCodigoInsumo() {
        return codigoInsumo;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getSector() {
        return sector;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Insumo: " + codigoInsumo
                + " | Tipo: " + tipo
                + " | Cantidad: " + cantidad
                + " | Sector: " + sector
                + " | Fecha: " + fecha;
    }
}
