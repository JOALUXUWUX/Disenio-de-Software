
package catalogo;

public class Libro {
    private final String codigo;
    private final String titulo;
    private final String autor;
    private int cantidadEjemplares;

    public Libro(String codigo, String titulo, String autor, int cantidadEjemplares) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio.");
        }
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor no puede estar vacio.");
        }
        if (cantidadEjemplares < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    public void actualizarCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        cantidadEjemplares = cantidad;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                " | Titulo: " + titulo +
                " | Autor: " + autor +
                " | Ejemplares: " + cantidadEjemplares;
    }
}
