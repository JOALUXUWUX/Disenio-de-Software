package noticias;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Noticia {
    private final String titulo;
    private final String contenido;
    private final CategoriaNoticia categoria;
    private final LocalDateTime fechaPublicacion;

    public Noticia(String titulo, String contenido, CategoriaNoticia categoria) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (contenido == null || contenido.isBlank()) {
            throw new IllegalArgumentException("El contenido no puede estar vacío.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula.");
        }

        this.titulo = titulo;
        this.contenido = contenido;
        this.categoria = categoria;
        this.fechaPublicacion = LocalDateTime.now();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public CategoriaNoticia getCategoria() {
        return categoria;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "\nTítulo: " + titulo +
                "\nCategoría: " + categoria +
                "\nContenido: " + contenido +
                "\nFecha: " + fechaPublicacion.format(formato);
    }
}