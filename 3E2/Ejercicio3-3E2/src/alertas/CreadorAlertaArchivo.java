package alertas;

public class CreadorAlertaArchivo extends CreadorAlerta {

    @Override
    public CanalAlerta crearCanal() {
        return new AlertaArchivo();
    }
}