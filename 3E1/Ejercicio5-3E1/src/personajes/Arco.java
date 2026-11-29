package personajes;
public class Arco implements Arma {
    @Override
    public String getNombre() { return "Arco"; }
    @Override
    public void usar() { System.out.println("El arquero utiliza su arco."); }
}