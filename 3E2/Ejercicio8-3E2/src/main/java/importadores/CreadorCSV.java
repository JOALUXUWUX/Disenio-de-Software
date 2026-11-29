package importadores;

public class CreadorCSV extends CreadorImportador {

    @Override
    protected Importador crearImportador() {
        return new ImportadorCSV();
    }
}