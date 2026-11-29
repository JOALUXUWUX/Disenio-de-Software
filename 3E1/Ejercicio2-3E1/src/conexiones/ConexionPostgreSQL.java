package conexiones;

public class ConexionPostgreSQL implements ConexionBD {
    private final String servidor;
    private final String baseDatos;

    public ConexionPostgreSQL(String servidor, String baseDatos) {
        this.servidor = servidor;
        this.baseDatos = baseDatos;
    }

    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("Conectando a PostgreSQL...");
        System.out.println("Servidor: " + servidor);
        System.out.println("Base de datos: " + baseDatos);
        System.out.println("Consulta ejecutada: SELECT version();");
        System.out.println("Resultado: PostgreSQL funciona correctamente.");
    }
}