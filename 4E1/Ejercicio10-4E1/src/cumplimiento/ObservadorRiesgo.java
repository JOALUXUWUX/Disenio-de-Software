package cumplimiento;

public interface ObservadorRiesgo {
    void procesarEvento(EventoRiesgo evento) throws Exception;
}