package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.CopyOnWriteArrayList;

public class Producto implements SujetoPrecio {
    private final String id;
    private final String nombre;
    private BigDecimal precio;
    private final CopyOnWriteArrayList<ObservadorPrecio> observadores;

    public Producto(String id, String nombre, BigDecimal precioInicial) {
        if (id == null || id.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El ID y el nombre son obligatorios.");
        }
        validarPrecio(precioInicial);

        this.id = id;
        this.nombre = nombre;
        this.precio = precioInicial;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public synchronized BigDecimal getPrecio() {
        return precio;
    }

    @Override
    public void registrarObservador(ObservadorPrecio observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }
        observadores.addIfAbsent(observador);
    }

    @Override
    public void eliminarObservador(ObservadorPrecio observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(CambioPrecio cambio) {
        for (ObservadorPrecio observador : observadores) {
            observador.actualizarPrecio(cambio);
        }
    }

    synchronized void actualizarPrecio(BigDecimal nuevoPrecio) {
        validarPrecio(nuevoPrecio);

        BigDecimal precioAnterior = this.precio;

        if (nuevoPrecio.compareTo(precioAnterior) == 0) {
            System.out.println("El precio de " + nombre + " no cambió.");
            return;
        }

        this.precio = nuevoPrecio;

        if (nuevoPrecio.compareTo(precioAnterior) < 0) {
            BigDecimal descuento = precioAnterior
                    .subtract(nuevoPrecio)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(precioAnterior, 2, RoundingMode.HALF_UP);

            CambioPrecio cambio = new CambioPrecio(
                    id,
                    nombre,
                    precioAnterior,
                    nuevoPrecio,
                    descuento
            );

            System.out.println("\n[CATÁLOGO] Se detectó una reducción de precio.");
            notificarObservadores(cambio);
        } else {
            System.out.println("\n[CATÁLOGO] El precio de " + nombre +
                    " aumentó a $" + nuevoPrecio + ". No se generan alertas.");
        }
    }

    private static void validarPrecio(BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
    }

    @Override
    public String toString() {
        return nombre + " - $" + getPrecio();
    }
}