package divisas;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MercadoDivisas implements SujetoCotizacion {
    private final ConcurrentHashMap<String, BigDecimal> cotizaciones;
    private final CopyOnWriteArrayList<ObservadorCotizacion> observadores;

    public MercadoDivisas() {
        cotizaciones = new ConcurrentHashMap<>();
        observadores = new CopyOnWriteArrayList<>();
    }

    public void registrarDivisa(String divisa, BigDecimal precioInicial) {
        if (divisa == null || divisa.isBlank()
                || precioInicial == null
                || precioInicial.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Datos de divisa inválidos.");
        }

        String codigo = divisa.toUpperCase();

        if (cotizaciones.putIfAbsent(codigo, precioInicial) != null) {
            throw new IllegalArgumentException("La divisa ya está registrada.");
        }

        System.out.println("[MERCADO] Divisa registrada: " + codigo
                + " - $" + precioInicial);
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
            try {
                observador.actualizarCotizacion(cotizacion);
            } catch (RuntimeException e) {
                System.out.println("[MERCADO] Error al actualizar un observador: "
                        + e.getMessage());
            }
        }
    }

    public synchronized void actualizarCotizacion(String divisa, BigDecimal nuevoPrecio) {
        if (divisa == null || divisa.isBlank()
                || nuevoPrecio == null
                || nuevoPrecio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Datos de cotización inválidos.");
        }

        String codigo = divisa.toUpperCase();
        BigDecimal precioAnterior = cotizaciones.get(codigo);

        if (precioAnterior == null) {
            throw new IllegalArgumentException("La divisa no está registrada.");
        }

        if (precioAnterior.compareTo(nuevoPrecio) == 0) {
            System.out.println("\n[MERCADO] La cotización de " + codigo
                    + " no ha cambiado.");
            return;
        }

        cotizaciones.put(codigo, nuevoPrecio);

        Cotizacion nuevaCotizacion =
                new Cotizacion(codigo, precioAnterior, nuevoPrecio);

        System.out.println("\n[MERCADO] Nueva cotización: "
                + nuevaCotizacion);

        notificarObservadores(nuevaCotizacion);
    }

    public BigDecimal obtenerCotizacion(String divisa) {
        if (divisa == null) {
            return null;
        }
        return cotizaciones.get(divisa.toUpperCase());
    }
}