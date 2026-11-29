package repositorios;

public class CreadorLocal extends CreadorAlmacenamiento {

    private final String directorio;

    public CreadorLocal(String directorio) {
        this.directorio = directorio;
    }

    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoLocal(directorio);
    }
}