package incendios;

public class ServicioConserjeria implements ObservadorEmergencia {

    @Override
    public void actualizar(EventoEmergencia evento) {
        System.out.println("\n[CONSERJERÍA]");
        System.out.println("Se recibió una notificación de emergencia.");
        System.out.println("Ubicación: Piso " + evento.getPiso());
        System.out.println("Zona: " + evento.getZona());
        System.out.println("Sensor involucrado: " + evento.getIdSensor());
        System.out.println("Se notifica al personal del edificio.");
    }
}