package cotizaciones;

public class GraficoCotizacion implements ObservadorCotizacion {

    @Override
    public void actualizar(Cotizacion cotizacion) {
        System.out.println("\n[GRÁFICO DE COTIZACIÓN]");
        System.out.println("Actualizando gráfico del activo: " +
                cotizacion.getSimbolo());
        System.out.printf("Nuevo punto del gráfico: $%.2f%n",
                cotizacion.getPrecioActual());
    }
}