package monitoreo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BusEventos implements AutoCloseable {
    private final ConcurrentHashMap<TipoAlerta, CopyOnWriteArrayList<ObservadorAlerta>> suscripciones;
    private final ExecutorService ejecutor;
    private boolean cerrado;

    public BusEventos(int cantidadHilos) {
        if (cantidadHilos <= 0) {
            throw new IllegalArgumentException("La cantidad de hilos debe ser mayor a cero.");
        }

        this.suscripciones = new ConcurrentHashMap<>();
        this.ejecutor = Executors.newFixedThreadPool(cantidadHilos);
        this.cerrado = false;
    }

    public synchronized void suscribir(TipoAlerta tipo, ObservadorAlerta observador) {
        verificarAbierto();

        if (tipo == null || observador == null) {
            throw new IllegalArgumentException("El tipo y el observador son obligatorios.");
        }

        suscripciones.computeIfAbsent(
                tipo,
                clave -> new CopyOnWriteArrayList<>()
        ).addIfAbsent(observador);
    }

    public synchronized void cancelarSuscripcion(TipoAlerta tipo, ObservadorAlerta observador) {
        verificarAbierto();

        if (tipo == null || observador == null) {
            throw new IllegalArgumentException("El tipo y el observador son obligatorios.");
        }

        suscripciones.computeIfPresent(tipo, (clave, lista) -> {
            lista.remove(observador);
            return lista.isEmpty() ? null : lista;
        });
    }

    public synchronized void publicar(EventoSistema evento) {
        verificarAbierto();

        if (evento == null) {
            throw new IllegalArgumentException("El evento no puede ser nulo.");
        }

        CopyOnWriteArrayList<ObservadorAlerta> observadores =
                suscripciones.get(evento.tipo());

        if (observadores == null || observadores.isEmpty()) {
            System.out.println("\n[BUS] No hay observadores para: " + evento.tipo());
            return;
        }

        System.out.println("\n[BUS] Publicando evento: " + evento.tipo());
        System.out.println("[BUS] Observadores destinatarios: " + observadores.size());

        for (ObservadorAlerta observador : observadores) {
            ejecutor.execute(() -> {
                try {
                    observador.recibirEvento(evento);
                } catch (Exception e) {
                    System.out.println("[BUS] Error en un observador: " + e.getMessage());
                }
            });
        }
    }

    private void verificarAbierto() {
        if (cerrado) {
            throw new IllegalStateException("El bus de eventos está cerrado.");
        }
    }

    @Override
    public synchronized void close() {
        if (cerrado) {
            return;
        }

        cerrado = true;
        ejecutor.shutdown();

        try {
            if (!ejecutor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("[BUS] Tiempo de espera agotado. Cerrando tareas pendientes.");
                ejecutor.shutdownNow();

                if (!ejecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                    System.out.println("[BUS] Algunos procesos no finalizaron.");
                }
            }
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\n[BUS] Bus de eventos cerrado.");
    }
}