package fiscales;

import java.math.BigDecimal;

public final class FacturaArgentina implements ComprobanteFiscal {
    private final ContextoFiscal contexto;
    private final String codigoAutorizacion;
    private final String selloDigital;

    public FacturaArgentina(ContextoFiscal contexto, String codigoAutorizacion, String selloDigital) {
        this.contexto = contexto;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
    }

    @Override
    public String getPais() { return "Argentina"; }

    @Override
    public String getCodigoAutorizacion() { return codigoAutorizacion; }

    @Override
    public String getSelloDigital() { return selloDigital; }

    @Override
    public BigDecimal getImporte() { return contexto.getImporte(); }

    @Override
    public void mostrar() {
        System.out.println("\n=== FACTURA FISCAL ARGENTINA ===");
        System.out.println("Emisor: " + contexto.getNombreEmisor());
        System.out.println("CUIT emisor: " + contexto.getIdentificacionEmisor());
        System.out.println("Receptor: " + contexto.getNombreReceptor());
        System.out.println("CUIT receptor: " + contexto.getIdentificacionReceptor());
        System.out.println("Domicilio fiscal: " + contexto.getDomicilioFiscal());
        System.out.println("Condición fiscal: " + contexto.getCondicionFiscal());
        System.out.println("Importe: " + contexto.getImporte() + " " + contexto.getMoneda());
        System.out.println("Código de autorización simulado: " + codigoAutorizacion);
        System.out.println("Sello digital simulado: " + selloDigital);
    }
}