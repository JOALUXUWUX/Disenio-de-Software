package facturas;

public class CreadorFacturaPDF extends CreadorComprobante {

    @Override
    protected GeneradorComprobante crearGenerador() {
        return new GeneradorFacturaPDF();
    }
}