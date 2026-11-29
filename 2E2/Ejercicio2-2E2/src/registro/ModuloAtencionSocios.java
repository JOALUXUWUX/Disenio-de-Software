
package registro;

public class ModuloAtencionSocios {
    private final RegistroActividades registro;

    public ModuloAtencionSocios() {
        registro = RegistroActividades.getInstancia();
    }

    public void registrarAtencion(String socio, String motivo) {
        registro.registrarEvento("Atencion a socios",
                "Atencion al socio " + socio + ": " + motivo);
    }
}
