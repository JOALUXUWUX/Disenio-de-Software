package repositorios;

import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoNube implements Almacenamiento {

    private final Map<String, String> archivos = new HashMap<>();
    private final String nombreServicio;

    public AlmacenamientoNube(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) {
        archivos.put(nombreArchivo, contenido);
        System.out.println("Archivo enviado al almacenamiento en la nube.");
        System.out.println("Servicio: " + nombreServicio);
        System.out.println("Archivo: " + nombreArchivo);
    }

    @Override
    public String recuperar(String nombreArchivo) {
        String contenido = archivos.get(nombreArchivo);

        if (contenido == null) {
            System.out.println("El archivo no existe en el almacenamiento en la nube.");
            return null;
        }

        System.out.println("Archivo recuperado desde la nube.");
        return contenido;
    }
}