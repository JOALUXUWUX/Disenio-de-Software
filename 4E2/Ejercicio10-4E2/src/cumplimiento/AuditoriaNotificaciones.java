package cumplimiento;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AuditoriaNotificaciones {
    private final CopyOnWriteArrayList<RegistroAuditoria> registros =
            new CopyOnWriteArrayList<>();

    public void registrar(RegistroAuditoria registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        registros.add(registro);
    }

    public List<RegistroAuditoria> obtenerRegistros() {
        return List.copyOf(registros);
    }

    public void mostrarAuditoria() {
        System.out.println("\n========== AUDITORÍA DE NOTIFICACIONES ==========");

        if (registros.isEmpty()) {
            System.out.println("No existen registros.");
            return;
        }

        for (RegistroAuditoria registro : registros) {
            System.out.println(registro);
        }

        long exitosos = registros.stream()
                .filter(RegistroAuditoria::exitoso)
                .count();

        long fallidos = registros.size() - exitosos;

        System.out.println("\nTotal de notificaciones: " + registros.size());
        System.out.println("Notificaciones exitosas: " + exitosos);
        System.out.println("Notificaciones fallidas: " + fallidos);
        System.out.println("=================================================");
    }
}