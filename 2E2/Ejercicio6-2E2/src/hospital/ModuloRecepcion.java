
package hospital;

import java.time.LocalTime;

public class ModuloRecepcion {
    private final ConfiguracionHospital configuracion;

    public ModuloRecepcion() {
        configuracion = ConfiguracionHospital.getInstancia();
    }

    public void consultarConfiguracion() {
        System.out.println("MÓDULO DE RECEPCIÓN");
        configuracion.mostrarConfiguracion();
    }

    public void modificarNombre(String nombre) {
        configuracion.setNombreHospital(nombre);
    }

    public void modificarHorario(LocalTime apertura, LocalTime cierre) {
        if (apertura == null || cierre == null || !cierre.isAfter(apertura)) {
            System.out.println("Error: el horario de cierre debe ser posterior a la apertura.");
            return;
        }

        configuracion.setHorarioApertura(apertura);
        configuracion.setHorarioCierre(cierre);
    }

    public void modificarDuracionTurnos(int minutos) {
        configuracion.setDuracionTurnos(minutos);
    }
}
