package cotizaciones;

public class AlertaVolatilidad implements ObservadorCotizacion {
    private static final double UMBRAL_VOLATILIDAD = 5.0;

    @Override
    public void actualizar(Cotizacion cotizacion) {
        double variacion = cotizacion.getVariacionPorcentual();

        System.out.println("\n[ALERTA DE VOLATILIDAD]");

        if (Math.abs(variacion) >= UMBRAL_VOLATILIDAD) {
            System.out.printf(
                    "¡ALERTA! El activo %s presenta una variación de %+.2f%%%n",
                    cotizacion.getSimbolo(), variacion
            );
        } else {
            System.out.println("Sin alertas para " + cotizacion.getSimbolo());
        }
    }
}