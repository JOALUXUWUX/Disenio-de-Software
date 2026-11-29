package personajes;
public class Espada implements Arma {
    @Override
    public String getNombre() { return "Espada"; }
    @Override
    public void usar() { System.out.println("El guerrero utiliza su espada."); }
}