package incendios;

public class CentralAlarmas implements ObservadorEmergencia {

    @Override
    public void actualizar(EventoEmergencia evento) {
        System.out.println("\n[CENTRAL DE ALARMAS]");
        System.out.println("¡ALERTA DE EMERGENCIA!");
        System.out.println("Se recibió una señal de humo.");
        System.out.println(evento);
        System.out.println("Alarma central activada.");
    }
}