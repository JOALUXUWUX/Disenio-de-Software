
package biblioteca;

public class ModuloPrestamos {
    private final ConfiguracionBiblioteca configuracion;

    public ModuloPrestamos() {
        configuracion = ConfiguracionBiblioteca.getInstancia();
    }

    public void mostrarConfiguracion() {
        System.out.println("\n--- MODULO DE PRESTAMOS ---");
        configuracion.mostrarConfiguracion();
    }

    public void modificarMaximoLibros(int cantidad) {
        configuracion.setMaxLibrosPorSocio(cantidad);
        System.out.println("Maximo de libros actualizado desde Prestamos.");
    }
}
