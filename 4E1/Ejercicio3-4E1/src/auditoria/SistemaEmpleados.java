package auditoria;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SistemaEmpleados implements SujetoAuditoria {

    private final List<Empleado> empleados;
    private final CopyOnWriteArrayList<ObservadorAuditoria> observadores;

    public SistemaEmpleados() {
        empleados = new ArrayList<>();
        observadores = new CopyOnWriteArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorAuditoria observador) {
        if (observador != null) {
            observadores.addIfAbsent(observador);
        }
    }

    @Override
    public void eliminarObservador(ObservadorAuditoria observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(EventoAuditoria evento) {
        for (ObservadorAuditoria observador : observadores) {
            observador.actualizar(evento);
        }
    }

    public synchronized void agregarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo.");
        }

        if (buscarEmpleado(empleado.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un empleado con ese ID.");
        }

        empleados.add(empleado);

        EventoAuditoria evento = new EventoAuditoria(
                "ALTA DE EMPLEADO",
                empleado.toString()
        );

        notificarObservadores(evento);
    }

    public synchronized void modificarEmpleado(int id, String nuevoNombre, String nuevoPuesto) {
        Empleado empleado = buscarEmpleado(id);

        if (empleado == null) {
            System.out.println("No se encontró el empleado con ID: " + id);
            return;
        }

        String datosAnteriores = empleado.toString();

        if (nuevoNombre == null || nuevoNombre.isBlank()
                || nuevoPuesto == null || nuevoPuesto.isBlank()) {
            throw new IllegalArgumentException("Los datos del empleado no pueden estar vacíos.");
        }

        empleado.setNombre(nuevoNombre);
        empleado.setPuesto(nuevoPuesto);

        EventoAuditoria evento = new EventoAuditoria(
                "MODIFICACIÓN DE EMPLEADO",
                "Antes: " + datosAnteriores + " | Después: " + empleado
        );

        notificarObservadores(evento);
    }

    public synchronized void eliminarEmpleado(int id) {
        Empleado empleado = buscarEmpleado(id);

        if (empleado == null) {
            System.out.println("No se encontró el empleado con ID: " + id);
            return;
        }

        empleados.remove(empleado);

        EventoAuditoria evento = new EventoAuditoria(
                "BAJA DE EMPLEADO",
                empleado.toString()
        );

        notificarObservadores(evento);
    }

    private Empleado buscarEmpleado(int id) {
        for (Empleado empleado : empleados) {
            if (empleado.getId() == id) {
                return empleado;
            }
        }

        return null;
    }
}