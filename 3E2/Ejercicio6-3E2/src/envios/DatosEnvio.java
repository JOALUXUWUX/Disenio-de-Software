package envios;

public class DatosEnvio {
    private final double peso;
    private final double distancia;
    private final String zonaDestino;
    private final boolean sucursalDisponible;

    public DatosEnvio(double peso, double distancia, String zonaDestino, boolean sucursalDisponible) {
        if (peso <= 0) throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        if (distancia < 0) throw new IllegalArgumentException("La distancia no puede ser negativa.");
        if (zonaDestino == null || zonaDestino.isBlank()) throw new IllegalArgumentException("La zona de destino es obligatoria.");

        this.peso = peso;
        this.distancia = distancia;
        this.zonaDestino = zonaDestino.trim().toLowerCase();
        this.sucursalDisponible = sucursalDisponible;
    }

    public double getPeso() {
        return peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getZonaDestino() {
        return zonaDestino;
    }

    public boolean isSucursalDisponible() {
        return sucursalDisponible;
    }
}