package meteorologia;

public class Main {
    public static void main(String[] args) {
        SensorTemperatura sensor = new SensorTemperatura(20.0);

        PantallaTemperatura pantallaEntrada = new PantallaTemperatura("Pantalla de entrada");
        PantallaTemperatura pantallaRecepcion = new PantallaTemperatura("Pantalla de recepción");
        PantallaTemperatura pantallaOficina = new PantallaTemperatura("Pantalla de oficinas");

        System.out.println("=== ESTACIÓN METEOROLÓGICA ===");

        // Registrar observadores
        sensor.registrarObservador(pantallaEntrada);
        sensor.registrarObservador(pantallaRecepcion);
        sensor.registrarObservador(pantallaOficina);

        // Actualizar temperatura y notificar a todas las pantallas
        sensor.establecerTemperatura(25.5);

        // Desvincular una pantalla
        System.out.println("\n=== DESVINCULANDO UNA PANTALLA ===");
        sensor.eliminarObservador(pantallaOficina);

        // Solo las pantallas restantes reciben la actualización
        sensor.establecerTemperatura(30.0);

        // Registrar nuevamente una pantalla
        System.out.println("\n=== REGISTRANDO NUEVAMENTE LA PANTALLA ===");
        sensor.registrarObservador(pantallaOficina);

        sensor.establecerTemperatura(22.5);

        System.out.println("\n=== FIN DE LA SIMULACIÓN ===");
    }
}