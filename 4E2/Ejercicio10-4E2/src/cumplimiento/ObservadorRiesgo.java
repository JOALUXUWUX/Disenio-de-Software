package cumplimiento;

public interface ObservadorRiesgo {
    String obtenerNombre();

    void actualizar(EventoRiesgo evento) throws Exception;
}