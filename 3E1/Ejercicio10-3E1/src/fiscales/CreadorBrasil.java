package fiscales;

public final class CreadorBrasil extends CreadorComprobante {
    public CreadorBrasil() {
        super(new ValidadorBrasil());
    }

    @Override
    protected ComprobanteFiscal crearComprobante(
            ContextoFiscal contexto,
            GeneradorSeguridadFiscal.DatosSeguridad seguridad) {
        return new FacturaBrasil(contexto,
                seguridad.codigoAutorizacion(), seguridad.selloDigital());
    }
}