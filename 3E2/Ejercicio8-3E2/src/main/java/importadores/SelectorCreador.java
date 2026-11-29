package importadores;

import java.util.Map;

public class SelectorCreador {

    private final Map<String, CreadorImportador> creadores;

    public SelectorCreador() {
        creadores = Map.of(
                "CSV", new CreadorCSV(),
                "XML", new CreadorXML(),
                "JSON", new CreadorJSON()
        );
    }

    public CreadorImportador obtenerCreador(String formato) {
        CreadorImportador creador = creadores.get(formato.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException("Formato no soportado: " + formato);
        }

        return creador;
    }
}