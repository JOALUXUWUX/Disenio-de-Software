package cotizaciones;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MercadoBursatil implements SujetoCotizacion {
    private final Map<String, Double> precios;
    private final CopyOnWriteArrayList<ObservadorCotizacion> observadores;

    public MercadoBursatil() {
        precios = new ConcurrentHashMap<>();
        observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorCotizacion observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    @Override
    public void eliminarObservador(ObservadorCotizacion observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(Cotizacion cotizacion) {
        for (ObservadorCotizacion observador : observadores) {
            observador.actualizar(cotizacion);
        }
    }

    public void registrarActivo(String simbolo, double precioInicial) {
        if (simbolo == null || simbolo.isBlank() ||
                precioInicial <= 0 || !Double.isFinite(precioInicial)) {
            throw new IllegalArgumentException("Datos del activo inválidos.");
        }

        String clave = simbolo.toUpperCase();

        if (precios.putIfAbsent(clave, precioInicial) != null) {
            throw new IllegalArgumentException("El activo ya está registrado.");
        }

        System.out.printf(
                "Activo registrado: %s | Precio inicial: $%.2f%n",
                clave, precioInicial
        );
    }

    public void actualizarPrecio(String simbolo, double nuevoPrecio) {
        if (simbolo == null || simbolo.isBlank() ||
                nuevoPrecio <= 0 || !Double.isFinite(nuevoPrecio)) {
            throw new IllegalArgumentException("Datos de cotización inválidos.");
        }

        String clave = simbolo.toUpperCase();

        Double precioAnterior = precios.replace(clave, nuevoPrecio);

        if (precioAnterior == null) {
            throw new IllegalArgumentException("El activo no está registrado.");
        }

        Cotizacion cotizacion = new Cotizacion(
                clave, precioAnterior, nuevoPrecio
        );

        notificarObservadores(cotizacion);
    }
}