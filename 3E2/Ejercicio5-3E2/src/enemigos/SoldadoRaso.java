package enemigos;

public class SoldadoRaso extends Enemigo {

    public SoldadoRaso() {
        super(150, 20, 5.0, "Avanzar hacia el jugador y atacar");
    }

    @Override
    public String getTipo() {
        return "Soldado Raso";
    }
}