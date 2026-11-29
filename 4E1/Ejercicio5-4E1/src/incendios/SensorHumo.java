package incendios;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorHumo implements SujetoSensor {
    private final String id;
    private final int piso;
    private final String zona;
    private final CopyOnWriteArrayList<ObservadorEmergencia> observadores;

    public SensorHumo(String id, int piso, String zona) {
        this.id = id;
        this.piso = piso;
        this.zona = zona;
        this.observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorEmergencia observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    @Override
    public void eliminarObservador(ObservadorEmergencia observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(EventoEmergencia evento) {
        for (ObservadorEmergencia observador : observadores) {
            observador.actualizar(evento);
        }
    }

    public void detectarHumo() {
        System.out.println("\n¡DETECCIÓN DE HUMO!");
        System.out.println("Sensor activado: " + id);

        EventoEmergencia evento = new EventoEmergencia(
                id, piso, zona, "Detección de humo"
        );

        notificarObservadores(evento);
    }

    public String getId() {
        return id;
    }

    public int getPiso() {
        return piso;
    }

    public String getZona() {
        return zona;
    }
}