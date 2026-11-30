package domotica;

public class PersianaAutomatica implements ObservadorLuminosidad {
    private final String ubicacion;
    private EstadoPersiana estado;

    public PersianaAutomatica(String ubicacion) {
        this.ubicacion = ubicacion;
        this.estado = EstadoPersiana.ABIERTA;
    }

    @Override
    public void actualizarLuminosidad(int nivelLuminosidad) {
        if (nivelLuminosidad >= 70) {
            estado = EstadoPersiana.CERRADA;
        } else if (nivelLuminosidad >= 30) {
            estado = EstadoPersiana.PARCIAL;
        } else {
            estado = EstadoPersiana.ABIERTA;
        }

        System.out.println("[PERSIANA] " + ubicacion + ": " + estado);
    }

    public EstadoPersiana getEstado() {
        return estado;
    }
}