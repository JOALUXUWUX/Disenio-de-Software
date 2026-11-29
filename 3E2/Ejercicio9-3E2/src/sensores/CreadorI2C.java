package sensores;

public class CreadorI2C extends CreadorConector {

    @Override
    protected ConectorProtocolo crearConector() {
        return new ConectorI2C();
    }
}