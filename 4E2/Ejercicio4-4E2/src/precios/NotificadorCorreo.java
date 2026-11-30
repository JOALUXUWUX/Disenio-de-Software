package precios;

public class NotificadorCorreo implements ObservadorPrecio {
    private final String correoUsuario;

    public NotificadorCorreo(String correoUsuario) {
        if (correoUsuario == null || correoUsuario.isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }
        this.correoUsuario = correoUsuario;
    }

    @Override
    public void actualizarPrecio(CambioPrecio cambio) {
        System.out.println("\n[CORREO ELECTRÓNICO]");
        System.out.println("Destinatario: " + correoUsuario);
        System.out.println("¡El precio de un producto de tu lista de deseos bajó!");
        System.out.println(cambio);
    }
}