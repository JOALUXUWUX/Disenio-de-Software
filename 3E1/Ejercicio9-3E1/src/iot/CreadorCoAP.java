package iot;

public class CreadorCoAP extends CreadorConector {
    @Override
    public ConectorIoT crearConector() {
        return new ConectorCoAP();
    }
}