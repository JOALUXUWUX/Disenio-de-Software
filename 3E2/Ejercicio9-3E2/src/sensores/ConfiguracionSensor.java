package sensores;

import java.util.Map;

public class ConfiguracionSensor {
    private final String identificador;
    private final String protocolo;
    private final int direccion;
    private final Map<String, Integer> parametros;

    public ConfiguracionSensor(String identificador, String protocolo, int direccion,
                               Map<String, Integer> parametros) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacío.");
        }
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("El protocolo no puede estar vacío.");
        }
        if (direccion < 0) {
            throw new IllegalArgumentException("La dirección no puede ser negativa.");
        }

        this.identificador = identificador;
        this.protocolo = protocolo.toUpperCase();
        this.direccion = direccion;
        this.parametros = Map.copyOf(parametros);
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public int getDireccion() {
        return direccion;
    }

    public int obtenerParametro(String nombre, int valorPredeterminado) {
        return parametros.getOrDefault(nombre, valorPredeterminado);
    }

    public boolean simularFallo() {
        return parametros.getOrDefault("simularFallo", 0) == 1;
    }
}