package stock;

public class Producto {
    private final String nombre;
    private int stock;
    private final int umbralMinimo;

    public Producto(String nombre, int stockInicial, int umbralMinimo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (stockInicial < 0 || umbralMinimo < 0) {
            throw new IllegalArgumentException("El stock y el umbral no pueden ser negativos.");
        }

        this.nombre = nombre;
        this.stock = stockInicial;
        this.umbralMinimo = umbralMinimo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public int getUmbralMinimo() {
        return umbralMinimo;
    }

    public void disminuirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de venta debe ser mayor que cero.");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay suficiente stock disponible.");
        }

        stock -= cantidad;
    }

    @Override
    public String toString() {
        return nombre + " | Stock: " + stock + " | Umbral mínimo: " + umbralMinimo;
    }
}