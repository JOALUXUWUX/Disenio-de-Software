
package singleton;

public class Main {
    public static void main(String[] args) {
        GestorConexion gestor1 = GestorConexion.getInstance();
        GestorConexion gestor2 = GestorConexion.getInstance();

        System.out.println("--- PRUEBA SINGLETON ---");
        System.out.println("¿Es la misma instancia? " + (gestor1 == gestor2));

        System.out.println("\n--- CONEXION ---");
        gestor1.abrirConexion();
        gestor2.abrirConexion();

        System.out.println("\n--- OPERACIONES ---");
        gestor1.ejecutarConsulta("SELECT * FROM usuarios");
        gestor2.ejecutarActualizacion("UPDATE usuarios SET activo = true");

        System.out.println("\n--- ESTADO ---");
        System.out.println("¿Conexion activa? " + gestor1.estaConectada());

        System.out.println("\n--- CIERRE ---");
        gestor1.cerrarConexion();
    }
}
