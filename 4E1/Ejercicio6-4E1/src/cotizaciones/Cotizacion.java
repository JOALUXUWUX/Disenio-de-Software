package cotizaciones;

public class Cotizacion {
    private final String simbolo;
    private final double precioAnterior;
    private final double precioActual;
    private final double variacionPorcentual;

    public Cotizacion(String simbolo, double precioAnterior, double precioActual) {
        if (precioAnterior <= 0 || precioActual <= 0 ||
                !Double.isFinite(precioAnterior) || !Double.isFinite(precioActual)) {
            throw new IllegalArgumentException("Los precios deben ser positivos y válidos.");
        }

        this.simbolo = simbolo;
        this.precioAnterior = precioAnterior;
        this.precioActual = precioActual;
        this.variacionPorcentual =
                ((precioActual - precioAnterior) / precioAnterior) * 100;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public double getPrecioAnterior() {
        return precioAnterior;
    }

    public double getPrecioActual() {
        return precioActual;
    }

    public double getVariacionPorcentual() {
        return variacionPorcentual;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Anterior: $%.2f | Actual: $%.2f | Variación: %+.2f%%",
                simbolo, precioAnterior, precioActual, variacionPorcentual
        );
    }
}