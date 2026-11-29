package envios;

public class ResultadoEnvio {
    private final double costoTotal;
    private final String tiempoEstimado;

    public ResultadoEnvio(double costoTotal, String tiempoEstimado) {
        this.costoTotal = costoTotal;
        this.tiempoEstimado = tiempoEstimado;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public String getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void mostrarResultado() {
        System.out.printf("Costo total: $%.2f%n", costoTotal);
        System.out.println("Tiempo estimado: " + tiempoEstimado);
    }
}