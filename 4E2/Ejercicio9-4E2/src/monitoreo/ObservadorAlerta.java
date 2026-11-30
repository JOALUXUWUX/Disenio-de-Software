package monitoreo;

@FunctionalInterface
public interface ObservadorAlerta {
    void recibirEvento(EventoSistema evento) throws Exception;
}