package cotizaciones;

public interface SujetoCotizacion {
    void registrarObservador(ObservadorCotizacion observador);
    void eliminarObservador(ObservadorCotizacion observador);
    void notificarObservadores(Cotizacion cotizacion);
}