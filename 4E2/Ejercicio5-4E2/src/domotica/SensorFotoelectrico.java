package domotica;

import java.util.concurrent.CopyOnWriteArrayList;

public class SensorFotoelectrico {
    private int nivelLuminosidad;
    private final CopyOnWriteArrayList<ObservadorLuminosidad> observadores;

    public SensorFotoelectrico(int nivelInicial) {
        if (nivelInicial < 0 || nivelInicial > 100) {
            throw new IllegalArgumentException("La luminosidad debe estar entre 0 y 100.");
        }
        this.nivelLuminosidad = nivelInicial;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    public void registrarObservador(ObservadorLuminosidad observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    public void eliminarObservador(ObservadorLuminosidad observador) {
        observadores.remove(observador);
    }

    public void cambiarLuminosidad(int nuevoNivel) {
        if (nuevoNivel < 0 || nuevoNivel > 100) {
            throw new IllegalArgumentException("La luminosidad debe estar entre 0 y 100.");
        }

        if (nuevoNivel == nivelLuminosidad) {
            System.out.println("\nLa luminosidad no ha cambiado.");
            return;
        }

        nivelLuminosidad = nuevoNivel;
        System.out.println("\n[SENSOR] Luminosidad exterior: " + nivelLuminosidad + "%");
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (ObservadorLuminosidad observador : observadores) {
            observador.actualizarLuminosidad(nivelLuminosidad);
        }
    }

    public int getNivelLuminosidad() {
        return nivelLuminosidad;
    }
}