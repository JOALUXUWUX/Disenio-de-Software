
package registro;

public class ModuloPrestamos {
    private final RegistroActividades registro;

    public ModuloPrestamos() {
        registro = RegistroActividades.getInstancia();
    }

    public void registrarPrestamo(String socio, String libro) {
        registro.registrarEvento("Prestamos",
                "El socio " + socio + " retiro el libro: " + libro);
    }
}
