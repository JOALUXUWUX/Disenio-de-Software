package alertas;

public abstract class CreadorAlerta {

    public abstract CanalAlerta crearCanal();

    public void notificar(String mensaje) {
        CanalAlerta canal = crearCanal();
        canal.enviarAlerta(mensaje);
    }
}