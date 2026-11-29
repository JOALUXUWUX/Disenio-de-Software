package turnos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ModuloRecepcion recepcion = new ModuloRecepcion();
        PuestoAutoservicio autoservicio = new PuestoAutoservicio();

        String profesional = "Dra. Laura Gómez";
        LocalDate fecha = LocalDate.of(2026, 12, 1);
        LocalTime horarioSolicitado = LocalTime.of(9, 0);

        AdministradorTurnos administrador = AdministradorTurnos.getInstancia();

        System.out.println("========== ADMINISTRADOR DE TURNOS ==========");

        administrador.cargarHorario(profesional, fecha, LocalTime.of(9, 0));
        administrador.cargarHorario(profesional, fecha, LocalTime.of(9, 30));
        administrador.cargarHorario(profesional, fecha, LocalTime.of(10, 0));

        recepcion.consultarAgenda(profesional, fecha);

        ExecutorService ejecutor = Executors.newFixedThreadPool(20);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch finalSolicitudes = new CountDownLatch(20);

        AtomicInteger exitosas = new AtomicInteger(0);
        AtomicInteger rechazadas = new AtomicInteger(0);

        System.out.println("\nIniciando 20 solicitudes simultáneas...\n");

        for (int i = 1; i <= 20; i++) {
            final int numeroPaciente = i;

            ejecutor.execute(() -> {
                try {
                    inicio.await();

                    String paciente = "Paciente-" + numeroPaciente;

                    Turno turno;

                    if (numeroPaciente % 2 == 0) {
                        turno = recepcion.solicitarTurno(
                                paciente, profesional, fecha, horarioSolicitado
                        );
                    } else {
                        turno = autoservicio.solicitarTurno(
                                paciente, profesional, fecha, horarioSolicitado
                        );
                    }

                    if (turno != null) {
                        exitosas.incrementAndGet();
                    } else {
                        rechazadas.incrementAndGet();
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    finalSolicitudes.countDown();
                }
            });
        }

        inicio.countDown();
        finalSolicitudes.await();

        ejecutor.shutdown();
        ejecutor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("\n========== RESULTADOS ==========");
        System.out.println("Solicitudes exitosas: " + exitosas.get());
        System.out.println("Solicitudes rechazadas: " + rechazadas.get());

        recepcion.consultarAgenda(profesional, fecha);

        List<Turno> turnos = administrador.getTurnosReservados();

        if (!turnos.isEmpty()) {
            Turno turno = turnos.get(0);

            System.out.println("\n========== PRUEBA DE CANCELACIÓN ==========");
            recepcion.cancelarTurno(turno.getId());

            recepcion.consultarAgenda(profesional, fecha);
        }

        System.out.println("\n========== PRUEBA DE TURNO INEXISTENTE ==========");

        int reservasAntes = administrador.getCantidadReservados();

        recepcion.cancelarTurno(99999);

        int reservasDespues = administrador.getCantidadReservados();

        System.out.println("Reservas antes: " + reservasAntes);
        System.out.println("Reservas después: " + reservasDespues);

        System.out.println("\n========== VERIFICACIÓN SINGLETON ==========");
        System.out.println("¿Se utiliza la misma instancia? " +
                (administrador == AdministradorTurnos.getInstancia()));

        System.out.println("\n========== VERIFICACIÓN FINAL ==========");

        if (exitosas.get() == 1 && rechazadas.get() == 19 &&
                reservasAntes == 0 && reservasDespues == 0) {
            System.out.println("PRUEBA EXITOSA: No se produjeron reservas duplicadas.");
        } else {
            System.out.println("ERROR: Revisar los resultados de la simulación.");
        }
    }
}