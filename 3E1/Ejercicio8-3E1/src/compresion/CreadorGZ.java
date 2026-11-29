package compresion;

public class CreadorGZ extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorGZ();
    }
}