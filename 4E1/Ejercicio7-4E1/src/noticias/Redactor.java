package noticias;

public class Redactor {
    private final String nombre;
    private final SistemaPublicaciones sistema;

    public Redactor(String nombre, SistemaPublicaciones sistema) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del redactor no puede estar vacío.");
        }
        if (sistema == null) {
            throw new IllegalArgumentException("El sistema de publicaciones no puede ser nulo.");
        }

        this.nombre = nombre;
        this.sistema = sistema;
    }

    public void publicar(String titulo, String contenido, CategoriaNoticia categoria) {
        Noticia noticia = new Noticia(titulo, contenido, categoria);

        System.out.println("\nRedactor " + nombre + " está publicando...");
        sistema.publicarNoticia(noticia);
    }
}