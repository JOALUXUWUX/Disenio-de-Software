package meteorologia;

import java.util.ArrayList;
import java.util.List;

public class SensorTemperatura implements Sujeto {
    private final List<Observador> observadores;
    private double temperatura;

    public SensorTemperatura(double temperaturaInicial) {
        this.observadores = new ArrayList<>();
        this.temperatura = temperaturaInicial;
    }

    @Override
    public void registrarObservador(Observador observador) {
        if (observador == null) {
            throw new IllegalArgumentException("El observador no puede ser nulo.");
        }

        if (!observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado correctamente.");
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador desvinculado correctamente.");
        } else {
            System.out.println("El observador no estaba registrado.");
        }
    }

    @Override
    public void notificarObservadores() {
        for (Observador observador : List.copyOf(observadores)) {
            observador.actualizar(temperatura);
        }
    }

    public void establecerTemperatura(double nuevaTemperatura) {
        if (!Double.isFinite(nuevaTemperatura)) {
            throw new IllegalArgumentException("La temperatura debe ser un número válido.");
        }

        if (Double.compare(this.temperatura, nuevaTemperatura) != 0) {
            this.temperatura = nuevaTemperatura;
            System.out.println("\nNueva temperatura registrada: " + temperatura + " °C");
            notificarObservadores();
        }
    }

    public double getTemperatura() {
        return temperatura;
    }
}