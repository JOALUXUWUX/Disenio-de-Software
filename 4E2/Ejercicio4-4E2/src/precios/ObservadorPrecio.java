package precios;

@FunctionalInterface
public interface ObservadorPrecio {
    void actualizarPrecio(CambioPrecio cambio);
}