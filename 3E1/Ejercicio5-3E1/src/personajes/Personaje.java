package personajes;
public interface Personaje {
    String getNombre();
    int getVida();
    int getAtaque();
    int getDefensa();
    Arma getArma();
    void mostrarInformacion();
}