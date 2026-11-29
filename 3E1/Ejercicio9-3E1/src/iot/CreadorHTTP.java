package iot;

public class CreadorHTTP extends CreadorConector {
    @Override
    public ConectorIoT crearConector() {
        return new ConectorHTTP();
    }
}