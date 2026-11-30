package inventario;

@FunctionalInterface
public interface ObservadorInventario {
    void actualizarStock(EventoStock evento);
}