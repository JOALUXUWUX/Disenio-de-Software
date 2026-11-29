package fiscales;

public abstract class CreadorComprobante {
    private final ValidadorFiscal validador;

    protected CreadorComprobante(ValidadorFiscal validador) {
        this.validador = validador;
    }

    protected abstract ComprobanteFiscal crearComprobante(
            ContextoFiscal contexto,
            GeneradorSeguridadFiscal.DatosSeguridad seguridad);

    public final ComprobanteFiscal crearYValidar(ContextoFiscal contexto) throws ExcepcionFiscal {
        if (contexto == null)
            throw new ExcepcionFiscal("El contexto fiscal no puede ser nulo.");

        validador.validar(contexto);

        GeneradorSeguridadFiscal.DatosSeguridad seguridad =
                GeneradorSeguridadFiscal.generar(contexto);

        return crearComprobante(contexto, seguridad);
    }
}