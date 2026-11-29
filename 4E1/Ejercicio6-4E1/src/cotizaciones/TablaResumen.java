package cotizaciones;

public class TablaResumen implements ObservadorCotizacion {

    @Override
    public void actualizar(Cotizacion cotizacion) {
        System.out.println("\n[TABLA DE RESUMEN]");
        System.out.println("Activo: " + cotizacion.getSimbolo());
        System.out.printf("Precio anterior: $%.2f%n",
                cotizacion.getPrecioAnterior());
        System.out.printf("Precio actual: $%.2f%n",
                cotizacion.getPrecioActual());
        System.out.printf("Variación: %+.2f%%%n",
                cotizacion.getVariacionPorcentual());
    }
}