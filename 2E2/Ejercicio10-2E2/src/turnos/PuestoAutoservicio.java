package turnos;

import java.time.LocalDate;
import java.time.LocalTime;

public class PuestoAutoservicio {
    private final AdministradorTurnos administrador;

    public PuestoAutoservicio() {
        administrador = AdministradorTurnos.getInstancia();
    }

    public Turno solicitarTurno(String paciente, String profesional,
                                LocalDate fecha, LocalTime horario) {
        Turno turno = administrador.reservarTurno(
                paciente, profesional, fecha, horario
        );

        if (turno != null) {
            System.out.println("[AUTOSERVICIO] Reserva confirmada: " + turno);
        } else {
            System.out.println("[AUTOSERVICIO] Horario ocupado o no disponible para " + paciente);
        }

        return turno;
    }

    public void consultarAgenda(String profesional, LocalDate fecha) {
        System.out.println("\n--- CONSULTA DESDE AUTOSERVICIO ---");
        administrador.mostrarAgenda(profesional, fecha);
    }

    public boolean cancelarTurno(int id) {
        return administrador.cancelarTurno(id);
    }
}