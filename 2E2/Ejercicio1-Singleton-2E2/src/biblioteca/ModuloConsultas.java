
package biblioteca;

public class ModuloConsultas {
    private final ConfiguracionBiblioteca configuracion;

    public ModuloConsultas() {
        configuracion = ConfiguracionBiblioteca.getInstancia();
    }

    public void mostrarConfiguracion() {
        System.out.println("\n--- MODULO DE CONSULTAS ---");
        configuracion.mostrarConfiguracion();
    }

    public void modificarPlazoDevolucion(int dias) {
        configuracion.setPlazoDevolucion(dias);
        System.out.println("Plazo de devolucion actualizado desde Consultas.");
    }
}
