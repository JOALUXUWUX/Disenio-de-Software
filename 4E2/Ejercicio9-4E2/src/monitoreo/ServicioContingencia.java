package monitoreo;

public class ServicioContingencia implements ObservadorAlerta {
    private final String nombre;

    public ServicioContingencia(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibirEvento(EventoSistema evento) {
        System.out.println("\n[CONTINGENCIA - " + nombre + "]");
        System.out.println("Procesando: " + evento.tipo());
        System.out.println("Severidad: " + evento.codigoSeveridad());

        switch (evento.tipo()) {
            case CPU -> System.out.println("Acción: Simulando redistribución de carga.");
            case MEMORIA -> System.out.println("Acción: Simulando liberación de memoria.");
            case DISCO -> System.out.println("Acción: Simulando aislamiento de unidad.");
        }

        if (evento.codigoSeveridad() >= 4) {
            System.out.println("¡ALERTA CRÍTICA! Se requiere atención prioritaria.");
        }
    }
}