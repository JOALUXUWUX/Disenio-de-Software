package conexion;

@FunctionalInterface
public interface ObservadorConexion {
    void actualizarEstado(EstadoConexion estado);
}