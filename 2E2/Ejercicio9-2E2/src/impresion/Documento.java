package impresion;

import java.time.LocalDateTime;

public class Documento {
    private final int id;
    private final String nombre;
    private final String sector;
    private final int cantidadPaginas;
    private final LocalDateTime fechaIngreso;

    public Documento(int id, String nombre, String sector, int cantidadPaginas) {
        if (id <= 0 || nombre == null || nombre.isBlank() ||
                sector == null || sector.isBlank() || cantidadPaginas <= 0) {
            throw new IllegalArgumentException("Datos del documento inválidos.");
        }
        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.cantidadPaginas = cantidadPaginas;
        this.fechaIngreso = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSector() {
        return sector;
    }

    public int getCantidadPaginas() {
        return cantidadPaginas;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    @Override
    public String toString() {
        return "Documento #" + id + " | " + nombre + " | Sector: " + sector +
                " | Páginas: " + cantidadPaginas;
    }
}