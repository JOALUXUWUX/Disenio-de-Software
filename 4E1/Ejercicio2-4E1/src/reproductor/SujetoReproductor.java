package reproductor;

public interface SujetoReproductor {
    void registrarObservador(ObservadorReproductor observador);
    void eliminarObservador(ObservadorReproductor observador);
    void notificarObservadores();
}