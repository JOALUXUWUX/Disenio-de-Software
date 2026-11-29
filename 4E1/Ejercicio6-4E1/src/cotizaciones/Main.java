package cotizaciones;

public class Main {

    public static void main(String[] args) {

        // Creación del mercado
        MercadoBursatil mercado = new MercadoBursatil();

        // Registro de activos
        mercado.registrarActivo("AAPL", 190.00);
        mercado.registrarActivo("MSFT", 420.00);
        mercado.registrarActivo("GOOGL", 170.00);

        // Creación de paneles observadores
        GraficoCotizacion grafico = new GraficoCotizacion();
        TablaResumen tabla = new TablaResumen();
        AlertaVolatilidad alerta = new AlertaVolatilidad();

        // Registro de observadores
        mercado.registrarObservador(grafico);
        mercado.registrarObservador(tabla);
        mercado.registrarObservador(alerta);

        System.out.println("\n==================================");
        System.out.println(" PANEL DE COTIZACIONES BURSÁTILES");
        System.out.println("==================================");

        // Primera actualización
        System.out.println("\n--- Actualización de AAPL ---");
        mercado.actualizarPrecio("AAPL", 195.00);

        // Segunda actualización
        System.out.println("\n--- Actualización de MSFT ---");
        mercado.actualizarPrecio("MSFT", 390.00);

        // Tercera actualización
        System.out.println("\n--- Actualización de GOOGL ---");
        mercado.actualizarPrecio("GOOGL", 172.00);

        // Eliminación temporal de un observador
        System.out.println("\n--- Se elimina temporalmente el gráfico ---");
        mercado.eliminarObservador(grafico);

        // Nueva actualización sin el gráfico
        System.out.println("\n--- Nueva actualización de AAPL ---");
        mercado.actualizarPrecio("AAPL", 205.00);

        // Registro de un nuevo observador
        ObservadorCotizacion nuevoPanel = cotizacion -> {
            System.out.println("\n[NUEVO PANEL]");
            System.out.println("Cotización recibida: " + cotizacion);
        };

        mercado.registrarObservador(nuevoPanel);

        // Actualización recibida por todos los observadores actuales
        System.out.println("\n--- Nueva actualización de MSFT ---");
        mercado.actualizarPrecio("MSFT", 415.00);

        System.out.println("\n==================================");
        System.out.println(" FIN DE LA SIMULACIÓN");
        System.out.println("==================================");
    }
}