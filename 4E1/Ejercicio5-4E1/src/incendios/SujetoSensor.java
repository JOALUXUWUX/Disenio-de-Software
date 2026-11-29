package incendios;

public interface SujetoSensor {
    void registrarObservador(ObservadorEmergencia observador);
    void eliminarObservador(ObservadorEmergencia observador);
    void notificarObservadores(EventoEmergencia evento);
}