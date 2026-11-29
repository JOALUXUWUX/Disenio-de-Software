package hardware;

public class Main {
    public static void main(String[] args) {
        ControladorDispositivo controlador1 = ControladorDispositivo.getInstance();
        ControladorDispositivo controlador2 = ControladorDispositivo.getInstance();

        System.out.println("=== ADMINISTRADOR DE DISPOSITIVOS ===");
        System.out.println("¿Es la misma instancia? " + (controlador1 == controlador2));

        System.out.println("\n--- ESTADO INICIAL ---");
        controlador1.leerEstado();
        System.out.println("¿Esta disponible? " + controlador1.estaDisponible());

        System.out.println("\n--- ENVIO DE COMANDOS ---");
        controlador1.enviarComando("INICIAR MOTOR");
        controlador2.enviarComando("MOVER BRAZO ROBOTICO");

        System.out.println("\n--- SIMULACION DE DISPOSITIVO OCUPADO ---");
        controlador1.establecerDisponibilidad(false);
        controlador2.enviarComando("DETENER MOTOR");

        System.out.println("\n--- RESTABLECER DISPONIBILIDAD ---");
        controlador2.establecerDisponibilidad(true);
        controlador1.enviarComando("DETENER MOTOR");

        System.out.println("\n--- ESTADO FINAL ---");
        controlador2.leerEstado();
        System.out.println("¿Esta disponible? " + controlador1.estaDisponible());

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}