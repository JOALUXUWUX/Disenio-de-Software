
package registro;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private final LocalDateTime fechaHora;
    private final String sector;
    private final String descripcion;

    public Evento(String sector, String descripcion) {
        if (sector == null || sector.isBlank() || descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Los datos del evento no pueden estar vacios.");
        }
        this.fechaHora = LocalDateTime.now();
        this.sector = sector;
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getSector() {
        return sector;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "[" + fechaHora.format(formato) + "] Sector: " + sector + " | Actividad: " + descripcion;
    }
}
