package conexion;

public class BarraEstado implements ObservadorConexion {

    @Override
    public void actualizarEstado(EstadoConexion estado) {
        switch (estado) {
            case CONECTADO ->
                    System.out.println("Barra de estado: La conexión de red está activa.");
            case DESCONECTADO ->
                    System.out.println("Barra de estado: No hay conexión de red.");
            case INTERMITENTE ->
                    System.out.println("Barra de estado: La conexión de red es inestable.");
        }
    }
}