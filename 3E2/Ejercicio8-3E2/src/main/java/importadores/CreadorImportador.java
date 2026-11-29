package importadores;

public abstract class CreadorImportador {

    protected abstract Importador crearImportador();

    public void procesarImportacion(String rutaArchivo) {
        Importador importador = crearImportador();
        importador.importar(rutaArchivo);
    }
}