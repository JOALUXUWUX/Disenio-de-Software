package sensores;

public class CreadorModBus extends CreadorConector {

    @Override
    protected ConectorProtocolo crearConector() {
        return new ConectorModBus();
    }
}