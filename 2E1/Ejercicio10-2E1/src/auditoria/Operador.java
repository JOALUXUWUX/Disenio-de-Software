
package auditoria;

import java.util.Random;

public class Operador implements Runnable {

    private final String nombre;
    private final String idSesion;
    private final AuditorSeguridad auditor;
    private final Random random = new Random();

    public Operador(String nombre, String idSesion) {
        this.nombre = nombre;
        this.idSesion = idSesion;
        this.auditor = AuditorSeguridad.INSTANCE;
    }

    @Override
    public void run() {

        String[] acciones = {
                "Transferencia realizada",
                "Modificacion de privilegios",
                "Consulta de informacion sensible",
                "Actualizacion de configuracion",
                "Validacion de seguridad"
        };

        for (int i = 0; i < 5; i++) {
            String accion = acciones[random.nextInt(acciones.length)];

            auditor.registrarEvento(idSesion, nombre, accion);

            try {
                Thread.sleep(random.nextInt(100) + 50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
