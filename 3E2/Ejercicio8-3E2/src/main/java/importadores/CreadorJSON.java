package importadores;

public class CreadorJSON extends CreadorImportador {

    @Override
    protected Importador crearImportador() {
        return new ImportadorJSON();
    }
}