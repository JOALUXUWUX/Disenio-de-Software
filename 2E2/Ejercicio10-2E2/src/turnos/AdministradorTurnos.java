package turnos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class AdministradorTurnos {
    private static class InstanciaHolder {
        private static final AdministradorTurnos INSTANCIA = new AdministradorTurnos();
    }

    private record ClaveAgenda(String profesional, LocalDate fecha) {}
    private record ClaveTurno(String profesional, LocalDate fecha, LocalTime horario) {}

    private final Map<ClaveAgenda, Set<LocalTime>> agendas;
    private final Map<ClaveTurno, Turno> reservas;
    private int siguienteId;

    private AdministradorTurnos() {
        agendas = new LinkedHashMap<>();
        reservas = new LinkedHashMap<>();
        siguienteId = 1;
    }

    public static AdministradorTurnos getInstancia() {
        return InstanciaHolder.INSTANCIA;
    }

    public synchronized void cargarHorario(String profesional, LocalDate fecha, LocalTime horario) {
        if (profesional == null || profesional.isBlank() ||
                fecha == null || horario == null) {
            throw new IllegalArgumentException("Datos del horario inválidos.");
        }

        ClaveAgenda clave = new ClaveAgenda(profesional, fecha);
        agendas.putIfAbsent(clave, new TreeSet<>());
        agendas.get(clave).add(horario);
    }

    public synchronized Turno reservarTurno(String paciente, String profesional,
                                            LocalDate fecha, LocalTime horario) {
        if (paciente == null || paciente.isBlank() ||
                profesional == null || profesional.isBlank() ||
                fecha == null || horario == null) {
            throw new IllegalArgumentException("Datos de reserva inválidos.");
        }

        ClaveAgenda agenda = new ClaveAgenda(profesional, fecha);
        ClaveTurno clave = new ClaveTurno(profesional, fecha, horario);

        if (!agendas.containsKey(agenda) ||
                !agendas.get(agenda).contains(horario)) {
            return null;
        }

        if (reservas.containsKey(clave)) {
            return null;
        }

        Turno turno = new Turno(siguienteId++, paciente, profesional, fecha, horario);
        reservas.put(clave, turno);

        return turno;
    }

    public synchronized boolean cancelarTurno(int id) {
        Iterator<Map.Entry<ClaveTurno, Turno>> iterator =
                reservas.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<ClaveTurno, Turno> entrada = iterator.next();

            if (entrada.getValue().getId() == id) {
                iterator.remove();
                System.out.println("Turno #" + id + " cancelado correctamente.");
                return true;
            }
        }

        System.out.println("No existe el turno #" + id + ".");
        return false;
    }

    public synchronized List<String> consultarAgenda(String profesional, LocalDate fecha) {
        ClaveAgenda clave = new ClaveAgenda(profesional, fecha);
        List<String> resultado = new ArrayList<>();

        if (!agendas.containsKey(clave)) {
            resultado.add("No existe una agenda para este profesional y fecha.");
            return Collections.unmodifiableList(resultado);
        }

        for (LocalTime horario : agendas.get(clave)) {
            ClaveTurno claveTurno = new ClaveTurno(profesional, fecha, horario);
            Turno turno = reservas.get(claveTurno);

            if (turno == null) {
                resultado.add(horario + " - DISPONIBLE");
            } else {
                resultado.add(horario + " - RESERVADO por " + turno.getPaciente());
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized List<Turno> getTurnosReservados() {
        return Collections.unmodifiableList(new ArrayList<>(reservas.values()));
    }

    public synchronized int getCantidadReservados() {
        return reservas.size();
    }

    public synchronized void mostrarAgenda(String profesional, LocalDate fecha) {
        System.out.println("\nAgenda de " + profesional + " - " + fecha);

        for (String horario : consultarAgenda(profesional, fecha)) {
            System.out.println(horario);
        }
    }
}