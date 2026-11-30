package precios;

public class PanelNotificacionesWeb implements ObservadorPrecio {
    private final String usuario;

    public PanelNotificacionesWeb(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío.");
        }
        this.usuario = usuario;
    }

    @Override
    public void actualizarPrecio(CambioPrecio cambio) {
        System.out.println("\n[PANEL DE NOTIFICACIONES WEB]");
        System.out.println("Usuario: " + usuario);
        System.out.println("¡Oferta disponible!");
        System.out.println(cambio);

        if (cambio.porcentajeRebaja().compareTo(java.math.BigDecimal.TEN) >= 0) {
            System.out.println("¡Aprovechá este descuento especial!");
        }
    }
}