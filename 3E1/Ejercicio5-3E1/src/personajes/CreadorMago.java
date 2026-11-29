package personajes;
public class CreadorMago extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Mago(80, 40, 10, new BastonMagico());
    }
}