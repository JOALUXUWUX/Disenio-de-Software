package fiscales;

public final class ServicioFiscal {
    private final RegistroCreadores registro;

    public ServicioFiscal(RegistroCreadores registro) {
        if (registro == null)
            throw new IllegalArgumentException("El registro no puede ser nulo.");

        this.registro = registro;
    }

    public ComprobanteFiscal emitir(ContextoFiscal contexto) throws ExcepcionFiscal {
        if (contexto == null)
            throw new ExcepcionFiscal("La solicitud fiscal no puede ser nula.");

        CreadorComprobante creador = registro.obtener(contexto.getPais());
        return creador.crearYValidar(contexto);
    }
}