package personajes;
public class Guerrero implements Personaje {
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final Arma arma;
    public Guerrero(int vida, int ataque, int defensa, Arma arma) {
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.arma = arma;
    }
    @Override
    public String getNombre() { return "Guerrero"; }
    @Override
    public int getVida() { return vida; }
    @Override
    public int getAtaque() { return ataque; }
    @Override
    public int getDefensa() { return defensa; }
    @Override
    public Arma getArma() { return arma; }
    @Override
    public void mostrarInformacion() {
        System.out.println("\n=== PERSONAJE CREADO ===");
        System.out.println("Clase: " + getNombre());
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defensa: " + defensa);
        System.out.println("Arma inicial: " + arma.getNombre());
    }
}