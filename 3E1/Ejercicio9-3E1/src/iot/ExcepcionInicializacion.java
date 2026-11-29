package iot;

public class ExcepcionInicializacion extends Exception {
    public ExcepcionInicializacion(String mensaje) {
        super(mensaje);
    }

    public ExcepcionInicializacion(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}