package compresion;

public abstract class CreadorCompresor {
    public abstract Compresor crearCompresor();

    public void ejecutarCompresion(String archivo) {
        Compresor compresor = crearCompresor();
        compresor.comprimir(archivo);
    }
}