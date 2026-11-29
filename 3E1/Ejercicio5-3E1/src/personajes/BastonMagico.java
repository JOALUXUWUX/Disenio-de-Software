package personajes;
public class BastonMagico implements Arma {
    @Override
    public String getNombre() { return "Bastón mágico"; }
    @Override
    public void usar() { System.out.println("El mago utiliza su bastón mágico."); }
}