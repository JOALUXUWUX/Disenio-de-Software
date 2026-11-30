package divisas;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;

public class TablaConversion implements ObservadorCotizacion {
    private final ConcurrentHashMap<String, BigDecimal> precios;

    public TablaConversion() {
        precios = new ConcurrentHashMap<>();
    }

    @Override
    public void actualizarCotizacion(Cotizacion cotizacion) {
        precios.put(cotizacion.getDivisa(), cotizacion.getPrecioActual());

        BigDecimal cantidad = new BigDecimal("100");
        BigDecimal conversion = cantidad.multiply(cotizacion.getPrecioActual());

        System.out.println("[TABLA] Cotización de "
                + cotizacion.getDivisa() + " actualizada.");
        System.out.println("[TABLA] 100 " + cotizacion.getDivisa()
                + " equivalen a $" + conversion);
    }

    public void mostrarCotizaciones() {
        System.out.println("\n===== TABLA DE COTIZACIONES =====");

        precios.forEach((divisa, precio) ->
                System.out.println(divisa + ": $" + precio));
    }
}