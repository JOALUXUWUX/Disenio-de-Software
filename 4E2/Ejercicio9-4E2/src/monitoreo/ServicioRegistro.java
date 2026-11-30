package monitoreo;

import java.util.concurrent.atomic.AtomicInteger;

public class ServicioRegistro implements ObservadorAlerta {
    private final String nombre;
    private final AtomicInteger eventosRegistrados = new AtomicInteger();

    public ServicioRegistro(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibirEvento(EventoSistema evento) {
        int numero = eventosRegistrados.incrementAndGet();

        System.out.println("\n[REGISTRO - " + nombre + "]");
        System.out.println("Evento registrado número: " + numero);
        System.out.println(evento);
    }

    public void mostrarResumen() {
        System.out.println("\n===== RESUMEN DEL REGISTRO =====");
        System.out.println("Eventos procesados: " + eventosRegistrados.get());
    }
}