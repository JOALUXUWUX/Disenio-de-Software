package precios;

public interface SujetoPrecio {
    void registrarObservador(ObservadorPrecio observador);
    void eliminarObservador(ObservadorPrecio observador);
    void notificarObservadores(CambioPrecio cambio);
}