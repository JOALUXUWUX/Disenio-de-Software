package stock;

public interface ObservadorStock {
    void actualizar(String nombreProducto, int stockActual, int umbralMinimo);
}