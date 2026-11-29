package importadores;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ImportadorCSV implements Importador {

    @Override
    public void importar(String rutaArchivo) {
        Path ruta = Path.of(rutaArchivo);

        try (BufferedReader lector = Files.newBufferedReader(ruta)) {
            String linea;
            int numeroLinea = 1;

            System.out.println("\n--- IMPORTACION CSV ---");

            while ((linea = lector.readLine()) != null) {
                System.out.println("Registro " + numeroLinea + ": " + linea);
                numeroLinea++;
            }

            System.out.println("Importacion CSV completada.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo CSV: " + e.getMessage());
        }
    }
}