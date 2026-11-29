package compresion;

public class ServicioCompresion {
    private final CreadorCompresor creador;

    public ServicioCompresion(CreadorCompresor creador) {
        this.creador = creador;
    }

    public void comprimirArchivo(String archivo) {
        creador.ejecutarCompresion(archivo);
    }
}