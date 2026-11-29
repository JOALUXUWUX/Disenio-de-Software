package eventos;

import java.time.LocalDateTime;
import java.util.Map;

public class Evento {
    private final String tipo;
    private final Map<String, Object> payload;
    private final LocalDateTime fecha;

    public Evento(String tipo, Map<String, Object> payload) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de evento no puede estar vacío.");
        }
        if (payload == null) {
            throw new IllegalArgumentException("El payload no puede ser nulo.");
        }

        this.tipo = tipo;
        this.payload = Map.copyOf(payload);
        this.fecha = LocalDateTime.now();
    }

    public String getTipo() {
        return tipo;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "tipo='" + tipo + '\'' +
                ", payload=" + payload +
                ", fecha=" + fecha +
                '}';
    }
}