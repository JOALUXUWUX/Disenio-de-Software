
package reservas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorReservas {
    private static final int CAPACIDAD_MAXIMA = 10;
    private final List<Reserva> reservasActivas;

    private GestorReservas() {
        reservasActivas = new ArrayList<>();
    }

    private static class InstanciaHolder {
        private static final GestorReservas INSTANCIA = new GestorReservas();
    }

    public static GestorReservas getInstancia() {
        return InstanciaHolder.INSTANCIA;
    }

    public synchronized boolean registrarReserva(String idSocio) {
        if (idSocio == null || idSocio.isBlank()) {
            System.out.println("Reserva rechazada: identificador inválido.");
            return false;
        }

        for (Reserva reserva : reservasActivas) {
            if (reserva.getIdSocio().equalsIgnoreCase(idSocio)) {
                System.out.println("Reserva rechazada para " + idSocio
                        + ": el socio ya tiene una reserva.");
                return false;
            }
        }

        if (reservasActivas.size() >= CAPACIDAD_MAXIMA) {
            System.out.println("Reserva rechazada para " + idSocio
                    + ": no quedan lugares disponibles.");
            return false;
        }

        reservasActivas.add(new Reserva(idSocio));
        System.out.println("Reserva confirmada para el socio: " + idSocio);
        return true;
    }

    public synchronized boolean cancelarReserva(String idSocio) {
        if (idSocio == null || idSocio.isBlank()) {
            System.out.println("Cancelación rechazada: identificador inválido.");
            return false;
        }

        for (int i = 0; i < reservasActivas.size(); i++) {
            if (reservasActivas.get(i).getIdSocio().equalsIgnoreCase(idSocio)) {
                reservasActivas.remove(i);
                System.out.println("Reserva cancelada para el socio: " + idSocio);
                return true;
            }
        }

        System.out.println("No existe una reserva activa para el socio: " + idSocio);
        return false;
    }

    public synchronized int consultarLugaresDisponibles() {
        return CAPACIDAD_MAXIMA - reservasActivas.size();
    }

    public synchronized List<Reserva> consultarReservasActivas() {
        return Collections.unmodifiableList(new ArrayList<>(reservasActivas));
    }

    public synchronized void mostrarEstado() {
        System.out.println("\n========== ESTADO DE LA SALA ==========");
        System.out.println("Capacidad máxima: " + CAPACIDAD_MAXIMA);
        System.out.println("Reservas activas: " + reservasActivas.size());
        System.out.println("Lugares disponibles: " + consultarLugaresDisponibles());

        System.out.println("\nReservas registradas:");
        for (Reserva reserva : reservasActivas) {
            System.out.println(reserva);
        }
        System.out.println("=======================================\n");
    }
}
