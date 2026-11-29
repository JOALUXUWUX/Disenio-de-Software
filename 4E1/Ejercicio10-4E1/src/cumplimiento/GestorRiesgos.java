package cumplimiento;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorRiesgos {

    private final ConcurrentHashMap<String, Cliente> clientes = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<ObservadorRiesgo> observadores =
            new CopyOnWriteArrayList<>();
    private final AuditoriaNotificaciones auditoria;

    public GestorRiesgos(AuditoriaNotificaciones auditoria) {
        if (auditoria == null) {
            throw new IllegalArgumentException("La auditoría es obligatoria.");
        }
        this.auditoria = auditoria;
    }

    public void registrarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }

        if (clientes.putIfAbsent(cliente.id(), cliente) != null) {
            throw new IllegalArgumentException("El cliente ya se encuentra registrado.");
        }

        System.out.println("Cliente registrado: " + cliente.nombre());
    }

    public void registrarObservador(ObservadorRiesgo observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }

        observadores.addIfAbsent(observador);
    }

    public void eliminarObservador(ObservadorRiesgo observador) {
        observadores.remove(observador);
    }

    public synchronized void modificarPerfilRiesgo(
            String idCliente,
            NivelRiesgo nuevoRiesgo
    ) {
        if (nuevoRiesgo == null) {
            throw new IllegalArgumentException("El nuevo nivel de riesgo es obligatorio.");
        }

        Cliente clienteAnterior = clientes.get(idCliente);

        if (clienteAnterior == null) {
            throw new IllegalArgumentException("No existe un cliente con ese ID.");
        }

        if (clienteAnterior.nivelRiesgo() == nuevoRiesgo) {
            System.out.println("El perfil de riesgo no presenta modificaciones.");
            return;
        }

        Cliente clienteActualizado = new Cliente(
                clienteAnterior.id(),
                clienteAnterior.nombre(),
                nuevoRiesgo
        );

        clientes.put(idCliente, clienteActualizado);

        EventoRiesgo evento = new EventoRiesgo(
                UUID.randomUUID(),
                clienteAnterior.id(),
                clienteAnterior.nombre(),
                clienteAnterior.nivelRiesgo(),
                nuevoRiesgo,
                LocalDateTime.now()
        );

        System.out.println("\nSe modificó el perfil de riesgo.");
        System.out.println(evento);
        System.out.println("\nIniciando notificaciones regulatorias...");

        // Se utiliza una copia para trabajar con una lista estable de observadores.
        List<ObservadorRiesgo> destinatarios = List.copyOf(observadores);

        // Cada observador se ejecuta secuencialmente.
        for (ObservadorRiesgo observador : destinatarios) {
            String nombre = observador.getClass().getSimpleName();

            if (nombre.isBlank()) {
                nombre = observador.getClass().getName();
            }

            try {
                observador.procesarEvento(evento);

                auditoria.registrar(new RegistroNotificacion(
                        evento.idEvento(),
                        nombre,
                        RegistroNotificacion.EstadoNotificacion.EXITOSA,
                        "Procesamiento completado correctamente.",
                        LocalDateTime.now()
                ));

            } catch (Exception excepcion) {
                auditoria.registrar(new RegistroNotificacion(
                        evento.idEvento(),
                        nombre,
                        RegistroNotificacion.EstadoNotificacion.INCIDENCIA,
                        excepcion.getClass().getSimpleName() + ": " +
                                String.valueOf(excepcion.getMessage()),
                        LocalDateTime.now()
                ));

                System.out.println("Incidencia en " + nombre +
                        ": " + excepcion.getMessage());
            }
        }

        System.out.println("\nFinalizó la distribución del evento.");
    }

    public Cliente obtenerCliente(String idCliente) {
        return clientes.get(idCliente);
    }

    public AuditoriaNotificaciones obtenerAuditoria() {
        return auditoria;
    }
}