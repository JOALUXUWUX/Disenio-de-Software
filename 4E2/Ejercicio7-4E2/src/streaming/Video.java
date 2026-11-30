package streaming;

import java.time.LocalDateTime;

public record Video(
        String idCanal,
        String titulo,
        String descripcion,
        LocalDateTime fechaPublicacion
) {
    public Video {
        if (idCanal == null || idCanal.isBlank()) {
            throw new IllegalArgumentException("El identificador del canal es obligatorio.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción es obligatoria.");
        }
        if (fechaPublicacion == null) {
            throw new IllegalArgumentException("La fecha de publicación es obligatoria.");
        }
    }

    @Override
    public String toString() {
        return "Título: " + titulo
                + "\nDescripción: " + descripcion
                + "\nCanal: " + idCanal
                + "\nFecha: " + fechaPublicacion;
    }
}