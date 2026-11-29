
package prestamos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Prestamo {
    private final String idEjemplar;
    private final String socio;
    private final LocalDateTime fecha;

    public Prestamo(String idEjemplar, String socio) {
        if (idEjemplar == null || idEjemplar.isBlank()) {
            throw new IllegalArgumentException("El identificador del ejemplar no puede estar vacio.");
        }
        if (socio == null || socio.isBlank()) {
            throw new IllegalArgumentException("El nombre del socio no puede estar vacio.");
        }

        this.idEjemplar = idEjemplar;
        this.socio = socio;
        this.fecha = LocalDateTime.now();
    }

    public String getIdEjemplar() {
        return idEjemplar;
    }

    public String getSocio() {
        return socio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "Ejemplar: " + idEjemplar +
                " | Socio: " + socio +
                " | Fecha: " + fecha.format(formato);
    }
}
