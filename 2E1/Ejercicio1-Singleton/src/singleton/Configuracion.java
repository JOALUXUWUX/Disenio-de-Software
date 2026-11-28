
package singleton;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {

    private static Configuracion instancia;
    private Properties propiedades;

    // Constructor privado
    private Configuracion() {
        propiedades = new Properties();

        try (FileInputStream archivo = new FileInputStream("config.properties")) {
            propiedades.load(archivo);
            System.out.println("Configuracion cargada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al cargar la configuracion: " + e.getMessage());
        }
    }

    // Metodo de acceso global
    public static Configuracion getInstance() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    // Consultar un parametro por su clave
    public String obtenerParametro(String clave) {
        return propiedades.getProperty(clave);
    }
}
