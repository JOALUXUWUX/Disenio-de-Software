
package catalogo;

import java.util.List;

public class PantallaConsulta {
    private final CatalogoLibros catalogo;

    public PantallaConsulta() {
        catalogo = CatalogoLibros.getInstancia();
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- CATALOGO DESDE PANTALLA DE CONSULTA ---");

        List<Libro> libros = catalogo.obtenerTodosLosLibros();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    public void buscarPorTitulo(String titulo) {
        System.out.println("\n--- BUSQUEDA POR TITULO: " + titulo + " ---");

        List<Libro> resultados = catalogo.buscarPorTitulo(titulo);

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron libros.");
            return;
        }

        for (Libro libro : resultados) {
            System.out.println(libro);
        }
    }

    public void buscarPorAutor(String autor) {
        System.out.println("\n--- BUSQUEDA POR AUTOR: " + autor + " ---");

        List<Libro> resultados = catalogo.buscarPorAutor(autor);

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron libros.");
            return;
        }

        for (Libro libro : resultados) {
            System.out.println(libro);
        }
    }
}
