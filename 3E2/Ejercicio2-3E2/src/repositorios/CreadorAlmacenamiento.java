package repositorios;

public abstract class CreadorAlmacenamiento {

    public abstract Almacenamiento crearAlmacenamiento();

    public void ejecutarAlmacenamiento(String nombreArchivo, String contenido) {
        Almacenamiento almacenamiento = crearAlmacenamiento();
        almacenamiento.guardar(nombreArchivo, contenido);
    }
}