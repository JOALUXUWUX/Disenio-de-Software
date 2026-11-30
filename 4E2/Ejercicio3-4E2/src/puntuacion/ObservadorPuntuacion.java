package puntuacion;

@FunctionalInterface
public interface ObservadorPuntuacion {
    void actualizarPuntuacion(int puntuacion);
}