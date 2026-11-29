package facturas;

public class CreadorTicket extends CreadorComprobante {

    @Override
    protected GeneradorComprobante crearGenerador() {
        return new GeneradorTicket();
    }
}