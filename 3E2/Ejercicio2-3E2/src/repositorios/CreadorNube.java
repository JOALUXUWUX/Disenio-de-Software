package repositorios;

public class CreadorNube extends CreadorAlmacenamiento {

    private final String nombreServicio;

    public CreadorNube(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoNube(nombreServicio);
    }
}