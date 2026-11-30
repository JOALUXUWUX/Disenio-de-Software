package inventario;

public interface SujetoInventario {
    void registrarObservador(ObservadorInventario observador);
    void eliminarObservador(ObservadorInventario observador);
    void notificarObservadores(EventoStock evento);
}