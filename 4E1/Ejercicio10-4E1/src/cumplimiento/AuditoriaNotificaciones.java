package cumplimiento;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

public class AuditoriaNotificaciones {

    private final ConcurrentLinkedQueue<RegistroNotificacion> registros =
            new ConcurrentLinkedQueue<>();

    public void registrar(RegistroNotificacion registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        registros.add(registro);
    }

    public List<RegistroNotificacion> obtenerRegistros() {
        return List.copyOf(registros);
    }

    public List<RegistroNotificacion> obtenerRegistrosPorEvento(UUID idEvento) {
        return registros.stream()
                .filter(registro -> registro.idEvento().equals(idEvento))
                .toList();
    }

    public void mostrarAuditoria() {
        System.out.println("\n========== AUDITORÍA DE NOTIFICACIONES ==========");

        for (RegistroNotificacion registro : obtenerRegistros()) {
            System.out.println(registro);
        }

        System.out.println("=================================================");
    }
}