package divisas;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        MercadoDivisas mercado = new MercadoDivisas();

        GraficoTendencia grafico = new GraficoTendencia();
        TablaConversion tabla = new TablaConversion();
        AlarmaLimite alarma = new AlarmaLimite();

        // Registrar las cotizaciones iniciales.
        mercado.registrarDivisa("USD", new BigDecimal("1100.00"));
        mercado.registrarDivisa("EUR", new BigDecimal("1200.00"));

        // Configurar límites de las divisas.
        alarma.configurarLimite("USD", new BigDecimal("1150.00"));
        alarma.configurarLimite("EUR", new BigDecimal("1250.00"));

        // Registrar los observadores.
        mercado.registrarObservador(grafico);
        mercado.registrarObservador(tabla);
        mercado.registrarObservador(alarma);

        System.out.println("\n===== PANEL FINANCIERO DE DIVISAS =====");

        // Actualizar cotizaciones.
        mercado.actualizarCotizacion("USD", new BigDecimal("1125.00"));
        mercado.actualizarCotizacion("EUR", new BigDecimal("1230.00"));
        mercado.actualizarCotizacion("USD", new BigDecimal("1160.00"));
        mercado.actualizarCotizacion("EUR", new BigDecimal("1260.00"));

        // Mostrar información acumulada.
        grafico.mostrarHistorial();
        tabla.mostrarCotizaciones();

        // Eliminar un observador.
        System.out.println("\n===== ELIMINANDO OBSERVADOR =====");

        mercado.eliminarObservador(grafico);

        mercado.actualizarCotizacion("USD", new BigDecimal("1180.00"));

        // Agregar un nuevo observador sin modificar el mercado.
        System.out.println("\n===== AGREGANDO NUEVO OBSERVADOR =====");

        ObservadorCotizacion nuevoPanel = cotizacion ->
                System.out.println("[NUEVO PANEL] "
                        + cotizacion.getDivisa()
                        + " actualizado a $" + cotizacion.getPrecioActual());

        mercado.registrarObservador(nuevoPanel);

        mercado.actualizarCotizacion("EUR", new BigDecimal("1280.00"));

        System.out.println("\n===== FIN DE LA SIMULACION =====");
    }
}