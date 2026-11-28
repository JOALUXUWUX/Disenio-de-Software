package logger;

public class Main {
    public static void main(String[] args) {
        RegistroEventos logger1 = RegistroEventos.getInstance();
        RegistroEventos logger2 = RegistroEventos.getInstance();

        System.out.println("=== REGISTRO DE EVENTOS ===");
        System.out.println("¿Se utiliza la misma instancia? " + (logger1 == logger2));

        System.out.println("\n--- REGISTRO DE ACTIVIDADES ---");
        logger1.info("Aplicacion iniciada.");
        logger2.warning("Se detecto una advertencia.");
        logger1.error("Ocurrio un error de prueba.");

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}