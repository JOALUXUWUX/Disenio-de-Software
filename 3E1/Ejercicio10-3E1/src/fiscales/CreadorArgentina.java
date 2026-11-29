package fiscales;

public final class CreadorArgentina extends CreadorComprobante {
    public CreadorArgentina() {
        super(new ValidadorArgentina());
    }

    @Override
    protected ComprobanteFiscal crearComprobante(
            ContextoFiscal contexto,
            GeneradorSeguridadFiscal.DatosSeguridad seguridad) {
        return new FacturaArgentina(contexto,
                seguridad.codigoAutorizacion(), seguridad.selloDigital());
    }
}