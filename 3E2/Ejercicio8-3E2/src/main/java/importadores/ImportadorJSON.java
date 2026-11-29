package importadores;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;

public class ImportadorJSON implements Importador {

    @Override
    public void importar(String rutaArchivo) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode datos = mapper.readTree(Path.of(rutaArchivo).toFile());

            System.out.println("\n--- IMPORTACION JSON ---");
            mostrarDatos(datos, "");

            System.out.println("Importacion JSON completada.");

        } catch (Exception e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
        }
    }

    private void mostrarDatos(JsonNode nodo, String prefijo) {
        if (nodo.isObject()) {
            nodo.fields().forEachRemaining(campo ->
                    mostrarDatos(campo.getValue(), prefijo + campo.getKey() + "."));
        } else if (nodo.isArray()) {
            for (int i = 0; i < nodo.size(); i++) {
                mostrarDatos(nodo.get(i), prefijo + "[" + i + "].");
            }
        } else {
            System.out.println(prefijo.replaceAll("\\.$", "") + ": " + nodo.asText());
        }
    }
}