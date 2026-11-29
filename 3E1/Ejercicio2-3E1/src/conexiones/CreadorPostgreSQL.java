package conexiones;

public class CreadorPostgreSQL extends CreadorConexion {
    private final String servidor;
    private final String baseDatos;

    public CreadorPostgreSQL(String servidor, String baseDatos) {
        this.servidor = servidor;
        this.baseDatos = baseDatos;
    }

    @Override
    public ConexionBD crearConexion() {
        return new ConexionPostgreSQL(servidor, baseDatos);
    }
}