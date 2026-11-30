package puntuacion;

public interface SistemaPuntuacion {
    void registrarObservador(ObservadorPuntuacion observador);
    void eliminarObservador(ObservadorPuntuacion observador);
    void notificarObservadores();
}