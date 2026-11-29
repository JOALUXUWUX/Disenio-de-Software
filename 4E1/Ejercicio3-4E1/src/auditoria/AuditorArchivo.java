package auditoria;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class AuditorArchivo implements ObservadorAuditoria {

    private final Path archivo;

    public AuditorArchivo() {
        archivo = Path.of("bitacora.txt");
    }

    @Override
    public synchronized void actualizar(EventoAuditoria evento) {
        try {
            Files.writeString(
                    archivo,
                    evento.toString() + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("[AUDITORÍA] Evento guardado en bitacora.txt");

        } catch (IOException e) {
            System.err.println("Error al guardar la auditoría: " + e.getMessage());
        }
    }
}