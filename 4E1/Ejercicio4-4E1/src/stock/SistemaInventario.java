package stock;

import java.util.concurrent.CopyOnWriteArrayList;

public class SistemaInventario implements SujetoStock {
    private final Producto producto;
    private final CopyOnWriteArrayList<ObservadorStock> observadores;
    private boolean alertaActiva;

    public SistemaInventario(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }

        this.producto = producto;
        this.observadores = new CopyOnWriteArrayList<>();
        this.alertaActiva = producto.getStock() < producto.getUmbralMinimo();
    }

    @Override
    public void registrarObservador(ObservadorStock observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    @Override
    public void eliminarObservador(ObservadorStock observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorStock observador : observadores) {
            observador.actualizar(
                    producto.getNombre(),
                    producto.getStock(),
                    producto.getUmbralMinimo()
            );
        }
    }

    public void realizarVenta(int cantidad) {
        int stockAnterior = producto.getStock();

        producto.disminuirStock(cantidad);

        System.out.println("\nVENTA REALIZADA");
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Unidades vendidas: " + cantidad);
        System.out.println("Stock anterior: " + stockAnterior);
        System.out.println("Stock actual: " + producto.getStock());

        evaluarStock();
    }

    private void evaluarStock() {
        boolean stockBajo = producto.getStock() < producto.getUmbralMinimo();

        if (stockBajo && !alertaActiva) {
            alertaActiva = true;
            System.out.println("\n¡ALERTA! El stock está por debajo del umbral mínimo.");
            notificarObservadores();

        } else if (!stockBajo && alertaActiva) {
            alertaActiva = false;
            System.out.println("\nEl stock volvió a estar dentro del nivel permitido.");

        } else if (!stockBajo) {
            System.out.println("El stock se encuentra dentro del nivel permitido.");

        } else {
            System.out.println("La alerta de stock bajo continúa activa.");
        }
    }

    public Producto getProducto() {
        return producto;
    }
}