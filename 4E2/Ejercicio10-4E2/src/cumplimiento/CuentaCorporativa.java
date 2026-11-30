package cumplimiento;

import java.util.Objects;

public class CuentaCorporativa {
    private final String identificador;
    private final String titular;
    private NivelRiesgo nivelRiesgo;

    public CuentaCorporativa(String identificador, String titular, NivelRiesgo nivelRiesgo) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacío.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        }
        this.identificador = identificador;
        this.titular = titular;
        this.nivelRiesgo = Objects.requireNonNull(nivelRiesgo);
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTitular() {
        return titular;
    }

    public synchronized NivelRiesgo getNivelRiesgo() {
        return nivelRiesgo;
    }

    synchronized void cambiarNivelRiesgo(NivelRiesgo nuevoNivel) {
        this.nivelRiesgo = Objects.requireNonNull(nuevoNivel);
    }

    @Override
    public String toString() {
        return "Cuenta: " + identificador +
                " | Titular: " + titular +
                " | Riesgo: " + getNivelRiesgo();
    }
}