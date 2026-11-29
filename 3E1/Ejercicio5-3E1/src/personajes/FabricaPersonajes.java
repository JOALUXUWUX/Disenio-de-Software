package personajes;
public class FabricaPersonajes {
    public static CreadorPersonaje obtenerCreador(int tipo) {
        return switch (tipo) {
            case 1 -> new CreadorGuerrero();
            case 2 -> new CreadorMago();
            case 3 -> new CreadorArquero();
            default -> null;
        };
    }
}