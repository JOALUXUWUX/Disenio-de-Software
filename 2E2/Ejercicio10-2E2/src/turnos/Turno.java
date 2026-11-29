package turnos;

import java.time.LocalDate;
import java.time.LocalTime;

public class Turno {
    private final int id;
    private final String paciente;
    private final String profesional;
    private final LocalDate fecha;
    private final LocalTime horario;

    public Turno(int id, String paciente, String profesional, LocalDate fecha, LocalTime horario) {
        this.id = id;
        this.paciente = paciente;
        this.profesional = profesional;
        this.fecha = fecha;
        this.horario = horario;
    }

    public int getId() {
        return id;
    }

    public String getPaciente() {
        return paciente;
    }

    public String getProfesional() {
        return profesional;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return "Turno #" + id + " | Paciente: " + paciente +
                " | Profesional: " + profesional +
                " | Fecha: " + fecha +
                " | Horario: " + horario;
    }
}