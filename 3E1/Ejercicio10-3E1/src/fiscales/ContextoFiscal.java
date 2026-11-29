package fiscales;

import java.math.BigDecimal;
import java.util.Objects;

public final class ContextoFiscal {
    private final String pais;
    private final String identificacionEmisor;
    private final String nombreEmisor;
    private final String identificacionReceptor;
    private final String nombreReceptor;
    private final BigDecimal importe;
    private final String moneda;
    private final String domicilioFiscal;
    private final String condicionFiscal;
    private final String actividadEconomica;
    private final String regimenFiscal;

    public ContextoFiscal(String pais, String identificacionEmisor, String nombreEmisor,
                          String identificacionReceptor, String nombreReceptor,
                          BigDecimal importe, String moneda, String domicilioFiscal,
                          String condicionFiscal, String actividadEconomica, String regimenFiscal) {
        this.pais = limpiar(pais);
        this.identificacionEmisor = limpiar(identificacionEmisor);
        this.nombreEmisor = limpiar(nombreEmisor);
        this.identificacionReceptor = limpiar(identificacionReceptor);
        this.nombreReceptor = limpiar(nombreReceptor);
        this.importe = Objects.requireNonNull(importe, "El importe no puede ser nulo.");
        this.moneda = limpiar(moneda);
        this.domicilioFiscal = limpiar(domicilioFiscal);
        this.condicionFiscal = limpiar(condicionFiscal);
        this.actividadEconomica = limpiar(actividadEconomica);
        this.regimenFiscal = limpiar(regimenFiscal);
    }

    private static String limpiar(String valor) {
        return valor == null ? "" : valor.strip();
    }

    public String getPais() { return pais; }
    public String getIdentificacionEmisor() { return identificacionEmisor; }
    public String getNombreEmisor() { return nombreEmisor; }
    public String getIdentificacionReceptor() { return identificacionReceptor; }
    public String getNombreReceptor() { return nombreReceptor; }
    public BigDecimal getImporte() { return importe; }
    public String getMoneda() { return moneda; }
    public String getDomicilioFiscal() { return domicilioFiscal; }
    public String getCondicionFiscal() { return condicionFiscal; }
    public String getActividadEconomica() { return actividadEconomica; }
    public String getRegimenFiscal() { return regimenFiscal; }
}