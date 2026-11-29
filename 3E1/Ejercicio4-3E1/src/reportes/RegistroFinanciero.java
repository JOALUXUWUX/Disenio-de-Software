package reportes;

public class RegistroFinanciero {
    private final String concepto;
    private final String categoria;
    private final double monto;

    public RegistroFinanciero(String concepto, String categoria, double monto) {
        this.concepto = concepto;
        this.categoria = categoria;
        this.monto = monto;
    }

    public String getConcepto() {
        return concepto;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getMonto() {
        return monto;
    }
}