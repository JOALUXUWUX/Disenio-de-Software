
package monitoreo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.LongAdder;

public class ColectorMetricas {

    private static final int CAPACIDAD_MAXIMA = 1000;

    private final ConcurrentHashMap<String, LongAdder> contadores;
    private final ConcurrentHashMap<String, LongAdder> cantidadesLatencia;
    private final ConcurrentHashMap<String, LongAdder> totalesLatencia;
    private final ConcurrentLinkedDeque<MedicionLatencia> historialLatencias;

    private ColectorMetricas() {
        contadores = new ConcurrentHashMap<>();
        cantidadesLatencia = new ConcurrentHashMap<>();
        totalesLatencia = new ConcurrentHashMap<>();
        historialLatencias = new ConcurrentLinkedDeque<>();
        System.out.println("Colector de metricas inicializado.");
    }

    private static class Instancia {
        private static final ColectorMetricas INSTANCE = new ColectorMetricas();
    }

    public static ColectorMetricas getInstance() {
        return Instancia.INSTANCE;
    }

    public void incrementarContador(String nombre, long cantidad) {
        if (nombre == null || nombre.isBlank() || cantidad <= 0) {
            return;
        }

        contadores.computeIfAbsent(nombre, clave -> new LongAdder())
                .add(cantidad);
    }

    public void registrarLatencia(String componente, long milisegundos) {
        if (componente == null || componente.isBlank() || milisegundos < 0) {
            return;
        }

        // Actualizar los acumuladores de latencia.
        cantidadesLatencia.computeIfAbsent(componente, clave -> new LongAdder())
                .increment();

        totalesLatencia.computeIfAbsent(componente, clave -> new LongAdder())
                .add(milisegundos);

        // Agregar la medición al historial limitado.
        historialLatencias.addLast(
                new MedicionLatencia(componente, milisegundos)
        );

        // Eliminar mediciones antiguas si se supera la capacidad.
        while (historialLatencias.size() > CAPACIDAD_MAXIMA) {
            historialLatencias.pollFirst();
        }
    }

    public String exportarResumen() {
        StringBuilder resumen = new StringBuilder();

        resumen.append("\n========== RESUMEN DE METRICAS ==========\n");

        resumen.append("\n--- CONTADORES DE OPERACIONES ---\n");

        if (contadores.isEmpty()) {
            resumen.append("No hay contadores registrados.\n");
        } else {
            contadores.forEach((nombre, contador) ->
                    resumen.append(nombre)
                            .append(": ")
                            .append(contador.sum())
                            .append("\n")
            );
        }

        resumen.append("\n--- LATENCIAS PROMEDIO ---\n");

        if (cantidadesLatencia.isEmpty()) {
            resumen.append("No hay latencias registradas.\n");
        } else {
            cantidadesLatencia.forEach((componente, cantidad) -> {
                long total = totalesLatencia.get(componente).sum();
                long promedio = total / cantidad.sum();

                resumen.append(componente)
                        .append(": ")
                        .append(promedio)
                        .append(" ms de promedio")
                        .append(" (")
                        .append(cantidad.sum())
                        .append(" mediciones)\n");
            });
        }

        resumen.append("\nMediciones conservadas en historial: ")
                .append(historialLatencias.size())
                .append(" / ")
                .append(CAPACIDAD_MAXIMA);

        resumen.append("\n=========================================\n");

        return resumen.toString();
    }

    private static class MedicionLatencia {
        private final String componente;
        private final long milisegundos;

        public MedicionLatencia(String componente, long milisegundos) {
            this.componente = componente;
            this.milisegundos = milisegundos;
        }
    }
}
