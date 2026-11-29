
package catalogo;

public class PantallaPersonal {
    private final CatalogoLibros catalogo;

    public PantallaPersonal() {
        catalogo = CatalogoLibros.getInstancia();
    }

    public void incorporarLibro(String codigo, String titulo, String autor, int cantidad) {
        catalogo.agregarLibro(codigo, titulo, autor, cantidad);
    }

    public void actualizarEjemplares(String codigo, int cantidad) {
        catalogo.actualizarCantidad(codigo, cantidad);
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- CATALOGO DESDE PANTALLA DEL PERSONAL ---");

        for (Libro libro : catalogo.obtenerTodosLosLibros()) {
            System.out.println(libro);
        }
    }
}
