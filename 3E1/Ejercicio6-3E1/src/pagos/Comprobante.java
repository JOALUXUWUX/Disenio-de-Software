package pagos;
import java.util.UUID;

public class Comprobante {
    private final String codigo;
    private final String metodo;
    private final double montoOriginal;
    private final double comision;
    private final double total;
    private final boolean aprobado;

    public Comprobante(String metodo, double montoOriginal, double comision) {
        this.codigo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.metodo = metodo;
        this.montoOriginal = montoOriginal;
        this.comision = comision;
        this.total = montoOriginal + comision;
        this.aprobado = true;
    }

    public void mostrar() {
        System.out.println("\n=== COMPROBANTE DE TRANSACCIÓN ===");
        System.out.println("Código de operación: " + codigo);
        System.out.println("Estado: " + (aprobado ? "APROBADO" : "RECHAZADO"));
        System.out.println("Método: " + metodo);
        System.out.printf(java.util.Locale.US, "Monto original: $%.2f%n", montoOriginal);
        System.out.printf(java.util.Locale.US, "Comisión: $%.2f%n", comision);
        System.out.printf(java.util.Locale.US, "Total cobrado: $%.2f%n", total);
    }
}