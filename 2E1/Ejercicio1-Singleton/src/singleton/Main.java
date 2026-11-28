
package singleton;

public class Main {
    public static void main(String[] args) {

        Configuracion config1 = Configuracion.getInstance();
        Configuracion config2 = Configuracion.getInstance();

        System.out.println("\n--- CONFIGURACION ---");
        System.out.println("Aplicacion: " + config1.obtenerParametro("nombreAplicacion"));
        System.out.println("Idioma: " + config1.obtenerParametro("idioma"));
        System.out.println("Modo Debug: " + config1.obtenerParametro("modoDebug"));
        System.out.println("Maximo usuarios: " + config1.obtenerParametro("maxUsuarios"));

        System.out.println("\n--- PRUEBA SINGLETON ---");
        System.out.println("¿Ambas variables apuntan al mismo objeto?");
        System.out.println(config1 == config2);
    }
}
