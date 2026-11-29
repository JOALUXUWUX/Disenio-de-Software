package fiscales;

import java.math.BigDecimal;

public final class FacturaBrasil implements ComprobanteFiscal {
    private final ContextoFiscal contexto;
    private final String codigoAutorizacion;
    private final String selloDigital;

    public FacturaBrasil(ContextoFiscal contexto, String codigoAutorizacion, String selloDigital) {
        this.contexto = contexto;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
    }

    @Override
    public String getPais() { return "Brasil"; }

    @Override
    public String getCodigoAutorizacion() { return codigoAutorizacion; }

    @Override
    public String getSelloDigital() { return selloDigital; }

    @Override
    public BigDecimal getImporte() { return contexto.getImporte(); }

    @Override
    public void mostrar() {
        System.out.println("\n=== FACTURA FISCAL BRASILEÑA ===");
        System.out.println("Emisor: " + contexto.getNombreEmisor());
        System.out.println("CNPJ emisor: " + contexto.getIdentificacionEmisor());
        System.out.println("Receptor: " + contexto.getNombreReceptor());
        System.out.println("CNPJ receptor: " + contexto.getIdentificacionReceptor());
        System.out.println("Domicilio fiscal: " + contexto.getDomicilioFiscal());
        System.out.println("Régimen fiscal: " + contexto.getRegimenFiscal());
        System.out.println("Importe: " + contexto.getImporte() + " " + contexto.getMoneda());
        System.out.println("Código de autorización simulado: " + codigoAutorizacion);
        System.out.println("Sello digital simulado: " + selloDigital);
    }
}