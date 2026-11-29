package sensores;

public class CreadorSPI extends CreadorConector {

    @Override
    protected ConectorProtocolo crearConector() {
        return new ConectorSPI();
    }
}