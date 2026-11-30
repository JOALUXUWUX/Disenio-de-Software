package precios;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogoProductos {
    private final ConcurrentHashMap<String, Producto> productos;

    public CatalogoProductos() {
        this.productos = new ConcurrentHashMap<>();
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }

        Producto anterior = productos.putIfAbsent(producto.getId(), producto);

        if (anterior != null) {
            throw new IllegalArgumentException("Ya existe un producto con ese ID.");
        }

        System.out.println("[CATÁLOGO] Producto agregado: " + producto);
    }

    public void registrarObservador(String idProducto, ObservadorPrecio observador) {
        buscarProducto(idProducto).registrarObservador(observador);
    }

    public void eliminarObservador(String idProducto, ObservadorPrecio observador) {
        buscarProducto(idProducto).eliminarObservador(observador);
    }

    public void actualizarPrecio(String idProducto, BigDecimal nuevoPrecio) {
        Producto producto = buscarProducto(idProducto);

        System.out.println("\n[CATÁLOGO] Actualizando precio de " + producto.getNombre() + "...");
        producto.actualizarPrecio(nuevoPrecio);
    }

    public void mostrarProductos() {
        System.out.println("\n========== CATÁLOGO DE PRODUCTOS ==========");

        for (Producto producto : productos.values()) {
            System.out.println(producto);
        }

        System.out.println("===========================================");
    }

    private Producto buscarProducto(String idProducto) {
        Producto producto = productos.get(idProducto);

        if (producto == null) {
            throw new IllegalArgumentException("No existe un producto con ID: " + idProducto);
        }

        return producto;
    }
}