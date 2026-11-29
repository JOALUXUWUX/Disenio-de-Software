package incendios;

public class SistemaRociadores implements ObservadorEmergencia {

    @Override
    public void actualizar(EventoEmergencia evento) {
        System.out.println("\n[SISTEMA DE ROCIADORES]");
        System.out.println("Se recibió una alerta de humo.");
        System.out.println("Activando rociadores de la zona: " + evento.getZona());
        System.out.println("Piso afectado: " + evento.getPiso());
        System.out.println("Rociadores activados (simulación).");
    }
}