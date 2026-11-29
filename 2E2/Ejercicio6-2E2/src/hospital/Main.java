
package hospital;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA ADMINISTRATIVO DEL HOSPITAL ===\n");

        // Primera solicitud: se crea la instancia.
        ModuloRecepcion recepcion = new ModuloRecepcion();

        // Segunda solicitud: utiliza la instancia existente.
        ModuloConsultorios consultorios = new ModuloConsultorios();

        // Consultar configuración inicial.
        recepcion.consultarConfiguracion();
        consultorios.consultarConfiguracion();

        // Modificar parámetros desde recepción.
        System.out.println("=== MODIFICACIÓN DESDE RECEPCIÓN ===");
        recepcion.modificarNombre("Hospital San Martín");
        recepcion.modificarHorario(
                LocalTime.of(7, 30),
                LocalTime.of(19, 0)
        );
        recepcion.modificarDuracionTurnos(45);

        // Consultar los cambios desde consultorios.
        System.out.println("\n=== CONSULTA DESDE CONSULTORIOS ===");
        consultorios.consultarConfiguracion();

        // Probar validaciones.
        System.out.println("=== PRUEBAS DE VALIDACIÓN ===");
        recepcion.modificarDuracionTurnos(-10);
        recepcion.modificarHorario(
                LocalTime.of(20, 0),
                LocalTime.of(18, 0)
        );

        // Comprobar que no se crean nuevas instancias.
        ConfiguracionHospital primera = ConfiguracionHospital.getInstancia();
        ConfiguracionHospital segunda = ConfiguracionHospital.getInstancia();

        System.out.println("\n=== COMPROBACIÓN SINGLETON ===");
        System.out.println("¿Recepción y consultorios comparten instancia? "
                + (primera == segunda));

        System.out.println("¿Se mantiene la misma instancia? "
                + (primera == ConfiguracionHospital.getInstancia()));
    }
}
