package reproductor;

public class Main {

    public static void main(String[] args) {

        MotorReproduccion motor = new MotorReproduccion();

        BarraControl barra = new BarraControl();
        VentanaMiniatura ventana = new VentanaMiniatura();
        WidgetPrincipal widget = new WidgetPrincipal();

        motor.registrarObservador(barra);
        motor.registrarObservador(ventana);
        motor.registrarObservador(widget);

        System.out.println("=== SINCRONIZADOR DE REPRODUCTOR ===");

        System.out.println("\n--- Cambiar canción ---");
        motor.cambiarCancion("Bohemian Rhapsody - Queen");

        System.out.println("\n--- Pausar reproducción ---");
        motor.pausar();

        System.out.println("\n--- Reanudar reproducción ---");
        motor.reproducir();

        System.out.println("\n--- Cambiar canción nuevamente ---");
        motor.cambiarCancion("Numb - Linkin Park");

        System.out.println("\n--- Detener reproducción ---");
        motor.detener();
    }
}