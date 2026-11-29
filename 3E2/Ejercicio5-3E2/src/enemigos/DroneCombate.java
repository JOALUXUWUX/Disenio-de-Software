package enemigos;

public class DroneCombate extends Enemigo {

    public DroneCombate() {
        super(80, 15, 10.0, "Desplazamiento aereo y vigilancia");
    }

    @Override
    public String getTipo() {
        return "Drone de Combate";
    }
}