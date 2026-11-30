package inventario;

import java.time.LocalDateTime;
import java.util.concurrent.CopyOnWriteArrayList;

public class Inventario implements SujetoInventario {
    private final String nombreProducto;
    private int stock;
    private final CopyOnWriteArrayList<ObservadorInventario> observadores;

    public Inventario(String nombreProducto, int stockInicial) {
        if (nombreProducto == null || nombreProducto.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (stockInicial < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }

        this.nombreProducto = nombreProducto;
        this.stock = stockInicial;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorInventario observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }

        observadores.addIfAbsent(observador);
    }

    @Override
    public void eliminarObservador(ObservadorInventario observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(EventoStock evento) {
        for (ObservadorInventario observador : observadores) {
            try {
                observador.actualizarStock(evento);
            } catch (RuntimeException e) {
                System.out.println("Error al notificar a un observador: " + e.getMessage());
            }
        }
    }

    public synchronized void ingresarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        int stockAnterior = stock;
        stock += cantidad;

        EventoStock evento = new EventoStock(
                nombreProducto,
                stockAnterior,
                stock,
                cantidad,
                "INGRESO",
                LocalDateTime.now()
        );

        System.out.println("\nInventario actualizado: " + nombreProducto);
        notificarObservadores(evento);
    }

    public synchronized void retirarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay suficiente stock disponible.");
        }

        int stockAnterior = stock;
        stock -= cantidad;

        EventoStock evento = new EventoStock(
                nombreProducto,
                stockAnterior,
                stock,
                cantidad,
                "RETIRO",
                LocalDateTime.now()
        );

        System.out.println("\nInventario actualizado: " + nombreProducto);
        notificarObservadores(evento);
    }

    public synchronized int getStock() {
        return stock;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }
}