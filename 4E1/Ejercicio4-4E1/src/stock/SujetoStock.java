package stock;

public interface SujetoStock {
    void registrarObservador(ObservadorStock observador);
    void eliminarObservador(ObservadorStock observador);
    void notificarObservadores();
}