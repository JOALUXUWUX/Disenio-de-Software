package cumplimiento;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorRiesgos {
    private final CopyOnWriteArrayList<ObservadorRiesgo> observadores =
            new CopyOnWriteArrayList<>();

    private final AuditoriaNotificaciones auditoria;

    public GestorRiesgos(AuditoriaNotificaciones auditoria) {
        this.auditoria = Objects.requireNonNull(auditoria);
    }

    public void agregarObservador(ObservadorRiesgo observador) {
        Objects.requireNonNull(observador, "El observador no puede ser nulo.");
        observadores.addIfAbsent(observador);
    }

    public void eliminarObservador(ObservadorRiesgo observador) {
        observadores.remove(observador);
    }

    public synchronized void modificarNivelRiesgo(
            CuentaCorporativa cuenta,
            NivelRiesgo nuevoNivel
    ) {
        Objects.requireNonNull(cuenta, "La cuenta no puede ser nula.");
        Objects.requireNonNull(nuevoNivel, "El nivel de riesgo no puede ser nulo.");

        NivelRiesgo nivelAnterior = cuenta.getNivelRiesgo();

        if (nivelAnterior == nuevoNivel) {
            System.out.println("\nEl nivel de riesgo no ha cambiado.");
            return;
        }

        cuenta.cambiarNivelRiesgo(nuevoNivel);

        EventoRiesgo evento = new EventoRiesgo(
                cuenta.getIdentificador(),
                cuenta.getTitular(),
                nivelAnterior,
                nuevoNivel,
                LocalDateTime.now()
        );

        System.out.println("\n========== CAMBIO DE NIVEL DE RIESGO ==========");
        System.out.println(evento);
        System.out.println("Iniciando notificaciones regulatorias...\n");

        for (ObservadorRiesgo observador : observadores) {
            notificarObservador(observador, evento);
        }

        System.out.println("\nNotificaciones finalizadas.");
    }

    private void notificarObservador(
            ObservadorRiesgo observador,
            EventoRiesgo evento
    ) {
        String nombreSistema = observador.obtenerNombre();
        boolean exitoso = true;
        String detalle;

        try {
            observador.actualizar(evento);
            detalle = "Notificación procesada correctamente.";
            System.out.println("[OK] " + nombreSistema + " procesó la notificación.");
        } catch (Exception excepcion) {
            exitoso = false;
            detalle = excepcion.getClass().getSimpleName() +
                    ": " + Objects.toString(excepcion.getMessage(), "Sin detalles");

            System.out.println("[ERROR] " + nombreSistema +
                    " no pudo procesar la notificación: " + detalle);
        }

        RegistroAuditoria registro = new RegistroAuditoria(
                nombreSistema,
                evento.identificadorCuenta(),
                evento.nivelNuevo(),
                exitoso,
                detalle,
                LocalDateTime.now()
        );

        auditoria.registrar(registro);
    }
}