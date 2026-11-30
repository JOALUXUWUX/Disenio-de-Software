package inventario;

public class ModuloEstadisticas implements ObservadorInventario {
    private int cantidadMovimientos;
    private int totalIngresos;
    private int totalRetiros;

    @Override
    public void actualizarStock(EventoStock evento) {
        cantidadMovimientos++;

        if (evento.tipoOperacion().equals("INGRESO")) {
            totalIngresos += evento.cantidadModificada();
        } else if (evento.tipoOperacion().equals("RETIRO")) {
            totalRetiros += evento.cantidadModificada();
        }

        System.out.println("\n[MODULO DE ESTADISTICAS]");
        System.out.println("Producto: " + evento.nombreProducto());
        System.out.println("Stock actual: " + evento.stockNuevo());
        System.out.println("Movimientos registrados: " + cantidadMovimientos);
        System.out.println("Unidades ingresadas: " + totalIngresos);
        System.out.println("Unidades retiradas: " + totalRetiros);
    }

    public void mostrarResumen() {
        System.out.println("\n===== RESUMEN ESTADISTICO =====");
        System.out.println("Movimientos registrados: " + cantidadMovimientos);
        System.out.println("Total de unidades ingresadas: " + totalIngresos);
        System.out.println("Total de unidades retiradas: " + totalRetiros);
    }
}