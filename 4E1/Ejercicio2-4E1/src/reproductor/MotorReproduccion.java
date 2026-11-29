package reproductor;

import java.util.concurrent.CopyOnWriteArrayList;

public class MotorReproduccion implements SujetoReproductor {

    private final CopyOnWriteArrayList<ObservadorReproductor> observadores;
    private String tituloCancion;
    private EstadoReproduccion estado;

    public MotorReproduccion() {
        observadores = new CopyOnWriteArrayList<>();
        tituloCancion = "Sin reproducción";
        estado = EstadoReproduccion.DETENIDO;
    }

    @Override
    public void registrarObservador(ObservadorReproductor observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    @Override
    public void eliminarObservador(ObservadorReproductor observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        String tituloActual = tituloCancion;
        EstadoReproduccion estadoActual = estado;

        for (ObservadorReproductor observador : observadores) {
            observador.actualizar(tituloActual, estadoActual);
        }
    }

    public synchronized void cambiarCancion(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la canción no puede estar vacío.");
        }

        tituloCancion = titulo;
        estado = EstadoReproduccion.REPRODUCIENDO;
        notificarObservadores();
    }

    public synchronized void reproducir() {
        if (tituloCancion.equals("Sin reproducción")) {
            throw new IllegalStateException("Primero debe seleccionar una canción.");
        }

        if (estado != EstadoReproduccion.REPRODUCIENDO) {
            estado = EstadoReproduccion.REPRODUCIENDO;
            notificarObservadores();
        }
    }

    public synchronized void pausar() {
        if (estado == EstadoReproduccion.REPRODUCIENDO) {
            estado = EstadoReproduccion.PAUSADO;
            notificarObservadores();
        }
    }

    public synchronized void detener() {
        if (estado != EstadoReproduccion.DETENIDO) {
            estado = EstadoReproduccion.DETENIDO;
            notificarObservadores();
        }
    }
}