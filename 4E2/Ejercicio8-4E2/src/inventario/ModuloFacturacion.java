package inventario;

public class ModuloFacturacion implements ObservadorInventario {

    @Override
    public void actualizarStock(EventoStock evento) {
        System.out.println("\n[MODULO DE FACTURACION]");
        System.out.println("Se recibió una actualización de inventario.");
        System.out.println("Registrando movimiento para: " + evento.nombreProducto());
        System.out.println("Tipo de operación: " + evento.tipoOperacion());
        System.out.println("Cantidad involucrada: " + evento.cantidadModificada());
        System.out.println("Stock resultante: " + evento.stockNuevo());
    }
}