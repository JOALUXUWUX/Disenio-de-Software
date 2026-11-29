package cumplimiento;

public record Cliente(String id, String nombre, NivelRiesgo nivelRiesgo) {
    public Cliente {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del cliente no puede estar vacío.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (nivelRiesgo == null) {
            throw new IllegalArgumentException("El nivel de riesgo es obligatorio.");
        }
    }
}