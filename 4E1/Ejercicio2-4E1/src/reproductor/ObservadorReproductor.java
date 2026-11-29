package reproductor;

public interface ObservadorReproductor {
    void actualizar(String tituloCancion, EstadoReproduccion estado);
}