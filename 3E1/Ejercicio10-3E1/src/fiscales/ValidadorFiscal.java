package fiscales;

public interface ValidadorFiscal {
    void validar(ContextoFiscal contexto) throws ExcepcionFiscal;
}