package proyectos;

import java.util.concurrent.CopyOnWriteArrayList;

public class Tarea implements SujetoTarea {
    private final String nombre;
    private EstadoTarea estado;
    private final CopyOnWriteArrayList<ObservadorTarea> observadores;

    public Tarea(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la tarea no puede estar vacío.");
        }

        this.nombre = nombre;
        this.estado = EstadoTarea.PENDIENTE;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorTarea observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }

        observadores.addIfAbsent(observador);
    }

    @Override
    public void eliminarObservador(ObservadorTarea observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(EventoTarea evento) {
        for (ObservadorTarea observador : observadores) {
            observador.recibirCambio(evento);
        }
    }

    public synchronized void cambiarEstado(EstadoTarea nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El nuevo estado no puede ser nulo.");
        }

        if (estado == nuevoEstado) {
            System.out.println("La tarea ya se encuentra en el estado " + nuevoEstado + ".");
            return;
        }

        EstadoTarea estadoAnterior = estado;
        estado = nuevoEstado;

        EventoTarea evento = new EventoTarea(nombre, estadoAnterior, nuevoEstado);

        System.out.println("\nSe modificó el estado de la tarea: " + nombre);
        notificarObservadores(evento);
    }

    public String getNombre() {
        return nombre;
    }

    public EstadoTarea getEstado() {
        return estado;
    }
}