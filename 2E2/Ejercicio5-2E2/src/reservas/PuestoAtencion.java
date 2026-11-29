
package reservas;

public class PuestoAtencion implements Runnable {
    private final String idSocio;
    private final GestorReservas gestor;
    private final boolean cancelar;

    public PuestoAtencion(String idSocio) {
        this(idSocio, false);
    }

    public PuestoAtencion(String idSocio, boolean cancelar) {
        this.idSocio = idSocio;
        this.gestor = GestorReservas.getInstancia();
        this.cancelar = cancelar;
    }

    @Override
    public void run() {
        if (cancelar) {
            gestor.cancelarReserva(idSocio);
        } else {
            gestor.registrarReserva(idSocio);
        }
    }
}
