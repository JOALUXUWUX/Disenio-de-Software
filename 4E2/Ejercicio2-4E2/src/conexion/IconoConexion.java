package conexion;

public class IconoConexion implements ObservadorConexion {

    @Override
    public void actualizarEstado(EstadoConexion estado) {
        switch (estado) {
            case CONECTADO ->
                    System.out.println("Icono de red: [VERDE] Conectado.");
            case DESCONECTADO ->
                    System.out.println("Icono de red: [ROJO] Desconectado.");
            case INTERMITENTE ->
                    System.out.println("Icono de red: [AMARILLO] Conexión intermitente.");
        }
    }
}