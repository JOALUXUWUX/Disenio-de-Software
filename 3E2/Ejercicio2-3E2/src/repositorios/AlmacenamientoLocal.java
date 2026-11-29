package repositorios;

import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoLocal implements Almacenamiento {

    private final Map<String, String> archivos = new HashMap<>();
    private final String directorio;

    public AlmacenamientoLocal(String directorio) {
        this.directorio = directorio;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) {
        archivos.put(nombreArchivo, contenido);
        System.out.println("Archivo guardado en almacenamiento local.");
        System.out.println("Directorio: " + directorio);
        System.out.println("Archivo: " + nombreArchivo);
    }

    @Override
    public String recuperar(String nombreArchivo) {
        String contenido = archivos.get(nombreArchivo);

        if (contenido == null) {
            System.out.println("El archivo no existe en el almacenamiento local.");
            return null;
        }

        System.out.println("Archivo recuperado desde almacenamiento local.");
        return contenido;
    }
}