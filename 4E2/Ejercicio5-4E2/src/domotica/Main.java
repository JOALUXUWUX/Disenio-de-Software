package domotica;

public class Main {
    public static void main(String[] args) {
        SensorFotoelectrico sensor = new SensorFotoelectrico(50);

        PersianaAutomatica persianaSalon = new PersianaAutomatica("Salón");
        SistemaIluminacion iluminacion = new SistemaIluminacion();
        PanelDomotico panel = new PanelDomotico();

        // Registrar dispositivos observadores.
        sensor.registrarObservador(persianaSalon);
        sensor.registrarObservador(iluminacion);
        sensor.registrarObservador(panel);

        System.out.println("===== SISTEMA DOMOTICO INTELIGENTE =====");

        // Simular diferentes niveles de luminosidad.
        sensor.cambiarLuminosidad(90);
        sensor.cambiarLuminosidad(50);
        sensor.cambiarLuminosidad(15);

        // Incorporar un nuevo dispositivo sin modificar el sensor.
        System.out.println("\n===== AGREGANDO NUEVO DISPOSITIVO =====");

        PersianaAutomatica persianaDormitorio =
                new PersianaAutomatica("Dormitorio");

        sensor.registrarObservador(persianaDormitorio);

        sensor.cambiarLuminosidad(80);

        // Eliminar un dispositivo de las notificaciones.
        System.out.println("\n===== ELIMINANDO OBSERVADOR =====");

        sensor.eliminarObservador(panel);

        sensor.cambiarLuminosidad(20);

        System.out.println("\n===== FIN DE LA SIMULACION =====");
    }
}