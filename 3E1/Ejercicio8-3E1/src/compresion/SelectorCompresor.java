package compresion;

public class SelectorCompresor {
    public static CreadorCompresor obtenerCreador(String formato) {
        if (formato == null) {
            throw new IllegalArgumentException("El formato no puede estar vacío.");
        }

        return switch (formato.trim().toUpperCase()) {
            case "ZIP" -> new CreadorZIP();
            case "TAR" -> new CreadorTAR();
            case "GZ" -> new CreadorGZ();
            default -> throw new IllegalArgumentException("Formato de compresión no válido.");
        };
    }
}