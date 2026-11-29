package iot;

public class CreadorMQTT extends CreadorConector {
    @Override
    public ConectorIoT crearConector() {
        return new ConectorMQTT();
    }
}