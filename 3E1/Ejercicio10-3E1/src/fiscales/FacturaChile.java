package fiscales;

import java.math.BigDecimal;

public final class FacturaChile implements ComprobanteFiscal {
    private final ContextoFiscal contexto;
    private final String codigoAutorizacion;
    private final String selloDigital;

    public FacturaChile(ContextoFiscal contexto, String codigoAutorizacion, String selloDigital) {
        this.contexto = contexto;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
    }

    @Override
    public String getPais() { return "Chile"; }

    @Override
    public String getCodigoAutorizacion() { return codigoAutorizacion; }

    @Override
    public String getSelloDigital() { return selloDigital; }

    @Override
    public BigDecimal getImporte() { return contexto.getImporte(); }

    @Override
    public void mostrar() {
        System.out.println("\n=== FACTURA FISCAL CHILENA ===");
        System.out.println("Emisor: " + contexto.getNombreEmisor());
        System.out.println("RUT emisor: " + contexto.getIdentificacionEmisor());
        System.out.println("Receptor: " + contexto.getNombreReceptor());
        System.out.println("RUT receptor: " + contexto.getIdentificacionReceptor());
        System.out.println("Domicilio fiscal: " + contexto.getDomicilioFiscal());
        System.out.println("Actividad económica: " + contexto.getActividadEconomica());
        System.out.println("Importe: " + contexto.getImporte() + " " + contexto.getMoneda());
        System.out.println("Código de autorización simulado: " + codigoAutorizacion);
        System.out.println("Sello digital simulado: " + selloDigital);
    }
}