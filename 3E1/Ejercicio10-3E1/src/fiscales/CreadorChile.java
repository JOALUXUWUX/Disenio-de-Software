package fiscales;

public final class CreadorChile extends CreadorComprobante {
    public CreadorChile() {
        super(new ValidadorChile());
    }

    @Override
    protected ComprobanteFiscal crearComprobante(
            ContextoFiscal contexto,
            GeneradorSeguridadFiscal.DatosSeguridad seguridad) {
        return new FacturaChile(contexto,
                seguridad.codigoAutorizacion(), seguridad.selloDigital());
    }
}