package iot;

import java.util.concurrent.*;

public class GestorConexiones implements AutoCloseable {
    private final RegistroFactorias registro;
    private final GestorMetricas metricas;
    private final ConcurrentMap<String, ConectorIoT> conexiones = new ConcurrentHashMap<>();
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(5);

    public GestorConexiones(RegistroFactorias registro, GestorMetricas metricas) {
        this.registro = registro;
        this.metricas = metricas;
    }

    public CompletableFuture<ConectorIoT> crearConexionAsync(
            String protocolo,
            ConfiguracionIoT configuracion
    ) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                CreadorConector creador = registro.obtener(protocolo);
                ConectorIoT conector = creador.crearEInicializar(configuracion, metricas);

                conexiones.put(protocolo.toUpperCase(), conector);
                return conector;

            } catch (ExcepcionInicializacion | IllegalArgumentException e) {
                throw new CompletionException(e);
            }
        }, ejecutor);
    }

    public CompletableFuture<Void> reconectarAsync(String protocolo, ConfiguracionIoT configuracion) {
        return CompletableFuture.runAsync(() -> {
            ConectorIoT conector = conexiones.get(protocolo.toUpperCase());

            if (conector == null) {
                throw new CompletionException(
                        new IllegalArgumentException("No existe una conexión registrada para ese protocolo.")
                );
            }

            try {
                conector.reconectar(configuracion);
                metricas.registrar(protocolo.toUpperCase(), conector.getEstado());
            } catch (ExcepcionInicializacion e) {
                metricas.registrar(protocolo.toUpperCase(), conector.getEstado());
                throw new CompletionException(e);
            }
        }, ejecutor);
    }

    public void desconectar(String protocolo) {
        ConectorIoT conector = conexiones.get(protocolo.toUpperCase());

        if (conector != null) {
            conector.desconectar();
        } else {
            System.out.println("No existe una conexión para ese protocolo.");
        }
    }

    public void mostrarConexiones() {
        System.out.println("\n========== ESTADO DE CONEXIONES ==========");

        if (conexiones.isEmpty()) {
            System.out.println("No hay conexiones registradas.");
        }

        conexiones.forEach((protocolo, conector) ->
                System.out.println(protocolo + " -> " + conector.getEstado())
        );

        System.out.println("==========================================");
    }

    @Override
    public void close() {
        ejecutor.shutdown();

        try {
            if (!ejecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                ejecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            ejecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}