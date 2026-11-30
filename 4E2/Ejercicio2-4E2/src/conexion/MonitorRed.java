package conexion;

import java.util.concurrent.CopyOnWriteArrayList;

public class MonitorRed {
    private EstadoConexion estado;
    private final CopyOnWriteArrayList<ObservadorConexion> observadores;

    public MonitorRed(EstadoConexion estadoInicial) {
        if (estadoInicial == null) {
            throw new IllegalArgumentException("El estado inicial no puede ser nulo.");
        }

        this.estado = estadoInicial;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    public void agregarObservador(ObservadorConexion observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    public void eliminarObservador(ObservadorConexion observador) {
        observadores.remove(observador);
    }

    public void cambiarEstado(EstadoConexion nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El nuevo estado no puede ser nulo.");
        }

        if (estado != nuevoEstado) {
            estado = nuevoEstado;
            notificarObservadores();
        }
    }

    private void notificarObservadores() {
        for (ObservadorConexion observador : observadores) {
            observador.actualizarEstado(estado);
        }
    }
}