package divisas;

import java.util.ArrayList;
import java.util.List;

public class GraficoTendencia implements ObservadorCotizacion {
    private final List<Cotizacion> historial;

    public GraficoTendencia() {
        historial = new ArrayList<>();
    }

    @Override
    public void actualizarCotizacion(Cotizacion cotizacion) {
        historial.add(cotizacion);

        System.out.println("[GRAFICO] Actualizando tendencia de "
                + cotizacion.getDivisa());
        System.out.println("[GRAFICO] Nuevo punto agregado: $"
                + cotizacion.getPrecioActual());
    }

    public void mostrarHistorial() {
        System.out.println("\n===== HISTORIAL DEL GRAFICO =====");

        for (Cotizacion cotizacion : historial) {
            System.out.println(cotizacion);
        }
    }
}