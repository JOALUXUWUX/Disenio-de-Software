
package auditoria;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

public enum AuditorSeguridad {

    INSTANCE;

    private final List<EventoAuditoria> registros = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(0);
    private final ReentrantLock bloqueo = new ReentrantLock();

    public void registrarEvento(String idSesion, String operador, String accion) {

        if (idSesion == null || idSesion.isBlank()
                || operador == null || operador.isBlank()
                || accion == null || accion.isBlank()) {
            throw new IllegalArgumentException("Datos de auditoria invalidos.");
        }

        bloqueo.lock();

        try {
            long id = contador.incrementAndGet();
            Instant fecha = Instant.now();

            EventoAuditoria evento = new EventoAuditoria(
                    id, idSesion, operador, accion, fecha
            );

            registros.add(evento);

            System.out.println("Evento registrado: " + id);

        } finally {
            bloqueo.unlock();
        }
    }

    public int cantidadRegistros() {
        bloqueo.lock();

        try {
            return registros.size();
        } finally {
            bloqueo.unlock();
        }
    }

    public List<EventoAuditoria> obtenerTrazaCompleta() {
        bloqueo.lock();

        try {
            return List.copyOf(registros);
        } finally {
            bloqueo.unlock();
        }
    }

    public void mostrarTrazaCompleta() {
        List<EventoAuditoria> copia = obtenerTrazaCompleta();

        System.out.println("\n========== TRAZA DE AUDITORIA ==========");

        for (EventoAuditoria evento : copia) {
            System.out.println(evento);
        }

        System.out.println("========================================");
        System.out.println("Total de registros: " + copia.size());
    }
}
