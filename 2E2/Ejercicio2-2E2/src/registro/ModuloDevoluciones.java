
package registro;

public class ModuloDevoluciones {
    private final RegistroActividades registro;

    public ModuloDevoluciones() {
        registro = RegistroActividades.getInstancia();
    }

    public void registrarDevolucion(String socio, String libro) {
        registro.registrarEvento("Devoluciones",
                "El socio " + socio + " devolvio el libro: " + libro);
    }
}
