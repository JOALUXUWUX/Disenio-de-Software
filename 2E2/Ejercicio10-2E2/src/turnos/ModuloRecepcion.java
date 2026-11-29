package turnos;

import java.time.LocalDate;
import java.time.LocalTime;

public class ModuloRecepcion {
    private final AdministradorTurnos administrador;

    public ModuloRecepcion() {
        administrador = AdministradorTurnos.getInstancia();
    }

    public Turno solicitarTurno(String paciente, String profesional,
                                LocalDate fecha, LocalTime horario) {
        Turno turno = administrador.reservarTurno(
                paciente, profesional, fecha, horario
        );

        if (turno != null) {
            System.out.println("[RECEPCIÓN] Reserva confirmada: " + turno);
        } else {
            System.out.println("[RECEPCIÓN] Horario ocupado o no disponible para " + paciente);
        }

        return turno;
    }

    public void consultarAgenda(String profesional, LocalDate fecha) {
        System.out.println("\n--- CONSULTA DESDE RECEPCIÓN ---");
        administrador.mostrarAgenda(profesional, fecha);
    }

    public boolean cancelarTurno(int id) {
        return administrador.cancelarTurno(id);
    }
}