package stock;

public class Main {

    public static void main(String[] args) {
        Producto producto = new Producto("Teclado Mecánico", 20, 5);

        SistemaInventario inventario = new SistemaInventario(producto);

        DepartamentoCompras compras = new DepartamentoCompras();
        SistemaMarketing marketing = new SistemaMarketing();

        inventario.registrarObservador(compras);
        inventario.registrarObservador(marketing);

        System.out.println("==================================");
        System.out.println(" SISTEMA DE ALERTAS DE STOCK");
        System.out.println("==================================");
        System.out.println(producto);

        inventario.realizarVenta(8);
        inventario.realizarVenta(5);
        inventario.realizarVenta(4);

        System.out.println("\n--- Se elimina el observador de Marketing ---");
        inventario.eliminarObservador(marketing);

        inventario.realizarVenta(2);

        System.out.println("\n--- Se registra nuevamente Marketing ---");
        inventario.registrarObservador(marketing);

        inventario.realizarVenta(1);
    }
}