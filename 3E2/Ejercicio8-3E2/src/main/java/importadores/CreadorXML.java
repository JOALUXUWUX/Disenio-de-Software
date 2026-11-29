package importadores;

public class CreadorXML extends CreadorImportador {

    @Override
    protected Importador crearImportador() {
        return new ImportadorXML();
    }
}