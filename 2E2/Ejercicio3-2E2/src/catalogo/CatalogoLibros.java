
package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogoLibros {
    private static CatalogoLibros instancia;

    private final List<Libro> libros;

    private CatalogoLibros() {
        libros = new ArrayList<>();
    }

    public static synchronized CatalogoLibros getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoLibros();
        }
        return instancia;
    }

    public synchronized boolean agregarLibro(String codigo, String titulo, String autor, int cantidad) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }

        for (Libro libro : libros) {
            if (libro.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Error: ya existe un libro con ese codigo.");
                return false;
            }
        }

        Libro nuevoLibro = new Libro(codigo, titulo, autor, cantidad);
        libros.add(nuevoLibro);
        System.out.println("Libro agregado correctamente: " + titulo);
        return true;
    }

    public synchronized List<Libro> obtenerTodosLosLibros() {
        return Collections.unmodifiableList(new ArrayList<>(libros));
    }

    public synchronized List<Libro> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo de busqueda no puede estar vacio.");
        }

        List<Libro> resultado = new ArrayList<>();

        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(libro);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized List<Libro> buscarPorAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor de busqueda no puede estar vacio.");
        }

        List<Libro> resultado = new ArrayList<>();

        for (Libro libro : libros) {
            if (libro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultado.add(libro);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized boolean actualizarCantidad(String codigo, int cantidad) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        for (Libro libro : libros) {
            if (libro.getCodigo().equalsIgnoreCase(codigo)) {
                libro.actualizarCantidad(cantidad);
                System.out.println("Cantidad actualizada correctamente.");
                return true;
            }
        }

        System.out.println("No se encontro un libro con ese codigo.");
        return false;
    }
}
