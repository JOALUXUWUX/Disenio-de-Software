package conexiones;

public class GestorBaseDatos {
    private final ConexionBD conexion;

    public GestorBaseDatos(ConexionBD conexion) {
        this.conexion = conexion;
    }

    public void probarConexion() {
        conexion.ejecutarConsultaPrueba();
    }
}