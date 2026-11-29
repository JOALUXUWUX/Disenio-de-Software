package personajes;
public class CreadorArquero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Arquero(110, 30, 20, new Arco());
    }
}