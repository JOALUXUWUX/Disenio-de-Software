package compresion;

public class CreadorTAR extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorTAR();
    }
}