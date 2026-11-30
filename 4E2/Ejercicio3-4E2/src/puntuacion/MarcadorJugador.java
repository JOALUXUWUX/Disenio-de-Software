package puntuacion;

import java.util.concurrent.CopyOnWriteArrayList;

public class MarcadorJugador implements SistemaPuntuacion {
    private int puntuacion;
    private final CopyOnWriteArrayList<ObservadorPuntuacion> observadores;

    public MarcadorJugador() {
        this.puntuacion = 0;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorPuntuacion observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }
        observadores.addIfAbsent(observador);
    }

    @Override
    public void eliminarObservador(ObservadorPuntuacion observador) {
        observadores.remove(observador);
    }

    public synchronized void sumarPuntos(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("Los puntos deben ser mayores que cero.");
        }

        puntuacion += puntos;
        System.out.println("\n¡El jugador consiguió " + puntos + " puntos!");
        notificarObservadores();
    }

    public synchronized int getPuntuacion() {
        return puntuacion;
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorPuntuacion observador : observadores) {
            observador.actualizarPuntuacion(puntuacion);
        }
    }
}