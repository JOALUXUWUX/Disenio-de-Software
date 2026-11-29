package eventos;

import java.util.Map;

public class ServicioPagos {
    private final BusEventos bus;

    public ServicioPagos(BusEventos bus) {
        this.bus = bus;
    }

    public void aprobarPago(int idPago, int idUsuario, double monto) {
        System.out.println("\n[PAGOS] Aprobando pago: " + idPago);

        Evento evento = new Evento(
                "PagoAprobado",
                Map.of(
                        "idPago", idPago,
                        "idUsuario", idUsuario,
                        "monto", monto
                )
        );

        bus.publicar(evento);
    }
}