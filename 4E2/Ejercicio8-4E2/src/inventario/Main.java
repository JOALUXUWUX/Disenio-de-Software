package inventario;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario("Teclado Mecanico", 50);

        ModuloFacturacion facturacion = new ModuloFacturacion();
        ModuloEstadisticas estadisticas = new ModuloEstadisticas();

        inventario.registrarObservador(facturacion);
        inventario.registrarObservador(estadisticas);

        System.out.println("===== SISTEMA DE INVENTARIO =====");
        System.out.println("Producto: " + inventario.getNombreProducto());
        System.out.println("Stock inicial: " + inventario.getStock());

        System.out.println("\n--- PRIMER MOVIMIENTO ---");
        inventario.retirarStock(10);

        System.out.println("\n--- SEGUNDO MOVIMIENTO ---");
        inventario.ingresarStock(25);

        System.out.println("\n--- TERCER MOVIMIENTO ---");
        inventario.retirarStock(5);

        System.out.println("\n--- ELIMINANDO OBSERVADOR ---");
        inventario.eliminarObservador(facturacion);

        System.out.println("\n--- CUARTO MOVIMIENTO ---");
        inventario.ingresarStock(15);

        System.out.println("\n--- RESUMEN FINAL ---");
        estadisticas.mostrarResumen();

        System.out.println("\nStock final: " + inventario.getStock());
    }
}