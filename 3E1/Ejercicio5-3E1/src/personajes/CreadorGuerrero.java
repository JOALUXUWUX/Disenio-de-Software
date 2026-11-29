package personajes;
public class CreadorGuerrero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Guerrero(150, 25, 30, new Espada());
    }
}