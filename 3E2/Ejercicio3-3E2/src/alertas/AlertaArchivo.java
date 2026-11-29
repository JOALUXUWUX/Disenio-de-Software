package alertas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class AlertaArchivo implements CanalAlerta {

    private final Path archivo = Path.of("alertas.log");

    @Override
    public void enviarAlerta(String mensaje) {
        String registro = LocalDateTime.now() + " - " + mensaje + System.lineSeparator();

        try {
            Files.writeString(
                    archivo,
                    registro,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Alerta guardada correctamente en: " + archivo.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error al guardar la alerta: " + e.getMessage());
        }
    }
}