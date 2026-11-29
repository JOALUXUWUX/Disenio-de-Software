package eventos;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BusEventos implements AutoCloseable {
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<ObservadorEvento>> suscripciones;
    private final ExecutorService ejecutor;

    public BusEventos() {
        suscripciones = new ConcurrentHashMap<>();
        ejecutor = Executors.newFixedThreadPool(4);
    }

    public void suscribir(String tipoEvento, ObservadorEvento observador) {
        if (tipoEvento == null || tipoEvento.isBlank()) {
            throw new IllegalArgumentException("El tipo de evento no puede estar vacío.");
        }
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }

        suscripciones
                .computeIfAbsent(tipoEvento, tipo -> new CopyOnWriteArrayList<>())
                .addIfAbsent(observador);

        System.out.println("[BUS] Observador suscrito al evento: " + tipoEvento);
    }

    public void cancelarSuscripcion(String tipoEvento, ObservadorEvento observador) {
        CopyOnWriteArrayList<ObservadorEvento> observadores = suscripciones.get(tipoEvento);

        if (observadores != null) {
            observadores.remove(observador);

            if (observadores.isEmpty()) {
                suscripciones.remove(tipoEvento, observadores);
            }

            System.out.println("[BUS] Suscripción cancelada: " + tipoEvento);
        }
    }

    public void publicar(Evento evento) {
        if (evento == null) {
            throw new IllegalArgumentException("El evento no puede ser nulo.");
        }

        CopyOnWriteArrayList<ObservadorEvento> observadores =
                suscripciones.get(evento.getTipo());

        if (observadores == null || observadores.isEmpty()) {
            System.out.println("[BUS] No hay suscriptores para: " + evento.getTipo());
            return;
        }

        System.out.println("\n[BUS] Publicando evento: " + evento.getTipo());

        for (ObservadorEvento observador : observadores) {
            ejecutor.submit(() -> {
                try {
                    observador.recibirEvento(evento);
                } catch (Exception e) {
                    System.err.println("[BUS] Error en un observador de "
                            + evento.getTipo() + ": " + e.getMessage());
                }
            });
        }
    }

    @Override
    public void close() {
        ejecutor.shutdown();

        try {
            if (!ejecutor.awaitTermination(10, TimeUnit.SECONDS)) {
                ejecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\n[BUS] Motor de eventos finalizado.");
    }
}