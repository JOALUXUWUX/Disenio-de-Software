package conexiones;

public class CreadorSQLite extends CreadorConexion {
    private final String nombreBaseDatos;

    public CreadorSQLite(String nombreBaseDatos) {
        this.nombreBaseDatos = nombreBaseDatos;
    }

    @Override
    public ConexionBD crearConexion() {
        return new ConexionSQLite(nombreBaseDatos);
    }
}