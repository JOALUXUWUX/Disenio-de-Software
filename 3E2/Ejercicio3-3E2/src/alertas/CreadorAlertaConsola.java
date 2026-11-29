package alertas;

public class CreadorAlertaConsola extends CreadorAlerta {

    @Override
    public CanalAlerta crearCanal() {
        return new AlertaConsola();
    }
}