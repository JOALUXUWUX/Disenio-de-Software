
package hospital;

public class ModuloConsultorios {
    private final ConfiguracionHospital configuracion;

    public ModuloConsultorios() {
        configuracion = ConfiguracionHospital.getInstancia();
    }

    public void consultarConfiguracion() {
        System.out.println("MÓDULO DE CONSULTORIOS");
        configuracion.mostrarConfiguracion();
    }

    public void consultarDuracionTurnos() {
        System.out.println("Duración de cada turno: "
                + configuracion.getDuracionTurnos() + " minutos.");
    }
}
