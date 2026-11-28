
package singleton;

public class GestorConexion {
    private boolean conectada = false;

    // Constructor privado
    private GestorConexion() {
    }

    // Instancia unica
    private static class Instancia {
        private static final GestorConexion INSTANCE = new GestorConexion();
    }

    // Acceso global
    public static GestorConexion getInstance() {
        return Instancia.INSTANCE;
    }

    // Abrir conexion
    public synchronized void abrirConexion() {
        if (!conectada) {
            conectada = true;
            System.out.println("Conexion a la base de datos establecida.");
        } else {
            System.out.println("La conexion ya se encuentra activa.");
        }
    }

    // Ejecutar consulta
    public synchronized void ejecutarConsulta(String consulta) {
        if (conectada) {
            System.out.println("Ejecutando consulta: " + consulta);
            System.out.println("Consulta realizada correctamente.");
        } else {
            System.out.println("Error: no hay una conexion activa.");
        }
    }

    // Ejecutar actualizacion
    public synchronized void ejecutarActualizacion(String actualizacion) {
        if (conectada) {
            System.out.println("Ejecutando actualizacion: " + actualizacion);
            System.out.println("Actualizacion realizada correctamente.");
        } else {
            System.out.println("Error: no hay una conexion activa.");
        }
    }

    // Cerrar conexion
    public synchronized void cerrarConexion() {
        if (conectada) {
            conectada = false;
            System.out.println("Conexion cerrada.");
        } else {
            System.out.println("No existe una conexion activa.");
        }
    }

    public synchronized boolean estaConectada() {
        return conectada;
    }
}
