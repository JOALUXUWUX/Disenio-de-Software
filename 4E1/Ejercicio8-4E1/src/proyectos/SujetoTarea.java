package proyectos;

public interface SujetoTarea {
    void registrarObservador(ObservadorTarea observador);
    void eliminarObservador(ObservadorTarea observador);
    void notificarObservadores(EventoTarea evento);
}