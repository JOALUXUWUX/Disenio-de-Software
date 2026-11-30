package divisas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Cotizacion {
    private final String divisa;
    private final BigDecimal precioAnterior;
    private final BigDecimal precioActual;
    private final BigDecimal variacionPorcentual;

    public Cotizacion(String divisa, BigDecimal precioAnterior, BigDecimal precioActual) {
        if (divisa == null || divisa.isBlank()) {
            throw new IllegalArgumentException("La divisa no puede estar vacía.");
        }
        if (precioAnterior == null || precioActual == null
                || precioAnterior.compareTo(BigDecimal.ZERO) <= 0
                || precioActual.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Los precios deben ser mayores que cero.");
        }

        this.divisa = divisa.toUpperCase();
        this.precioAnterior = precioAnterior;
        this.precioActual = precioActual;

        this.variacionPorcentual = precioActual.subtract(precioAnterior)
                .multiply(new BigDecimal("100"))
                .divide(precioAnterior, 2, RoundingMode.HALF_UP);
    }

    public String getDivisa() {
        return divisa;
    }

    public BigDecimal getPrecioAnterior() {
        return precioAnterior;
    }

    public BigDecimal getPrecioActual() {
        return precioActual;
    }

    public BigDecimal getVariacionPorcentual() {
        return variacionPorcentual;
    }

    @Override
    public String toString() {
        return divisa + " | Anterior: $" + precioAnterior
                + " | Actual: $" + precioActual
                + " | Variación: " + variacionPorcentual + "%";
    }
}