package conexiones;

public class ConexionSQLite implements ConexionBD {
    private final String nombreBaseDatos;

    public ConexionSQLite(String nombreBaseDatos) {
        this.nombreBaseDatos = nombreBaseDatos;
    }

    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("Conectando a SQLite...");
        System.out.println("Base de datos: " + nombreBaseDatos);
        System.out.println("Consulta ejecutada: SELECT sqlite_version();");
        System.out.println("Resultado: SQLite funciona correctamente.");
    }
}