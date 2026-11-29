
package impresion;

public class Documento {
    private final String nombreArchivo;
    private final String autor;

    public Documento(String nombreArchivo, String autor) {
        this.nombreArchivo = nombreArchivo;
        this.autor = autor;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "Archivo: " + nombreArchivo + " | Autor: " + autor;
    }
}
