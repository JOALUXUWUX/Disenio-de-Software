package eventos;

import java.util.Map;

public class ServicioUsuarios {
    private final BusEventos bus;

    public ServicioUsuarios(BusEventos bus) {
        this.bus = bus;
    }

    public void registrarUsuario(int id, String nombre, String correo) {
        System.out.println("\n[USUARIOS] Registrando usuario: " + nombre);

        Evento evento = new Evento(
                "UsuarioRegistrado",
                Map.of(
                        "idUsuario", id,
                        "nombre", nombre,
                        "correo", correo
                )
        );

        bus.publicar(evento);
    }
}