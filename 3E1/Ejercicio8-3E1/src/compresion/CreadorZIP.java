package compresion;

public class CreadorZIP extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorZIP();
    }
}