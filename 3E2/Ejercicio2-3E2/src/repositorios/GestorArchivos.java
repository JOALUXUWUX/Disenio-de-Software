package repositorios;

public class GestorArchivos {

    private final Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardarArchivo(String nombreArchivo, String contenido) {
        if (nombreArchivo == null || nombreArchivo.isBlank()
                || contenido == null || contenido.isBlank()) {
            System.out.println("Error: los datos del archivo no pueden estar vacíos.");
            return;
        }

        almacenamiento.guardar(nombreArchivo, contenido);
    }

    public void recuperarArchivo(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            System.out.println("Error: debe ingresar un nombre de archivo.");
            return;
        }

        String contenido = almacenamiento.recuperar(nombreArchivo);

        if (contenido != null) {
            System.out.println("Contenido del archivo: " + contenido);
        }
    }
}