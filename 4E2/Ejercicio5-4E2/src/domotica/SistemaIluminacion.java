package domotica;

public class SistemaIluminacion implements ObservadorLuminosidad {
    private int intensidadLuces;

    public SistemaIluminacion() {
        this.intensidadLuces = 50;
    }

    @Override
    public void actualizarLuminosidad(int nivelLuminosidad) {
        if (nivelLuminosidad >= 70) {
            intensidadLuces = 20;
        } else if (nivelLuminosidad >= 30) {
            intensidadLuces = 50;
        } else {
            intensidadLuces = 100;
        }

        System.out.println("[ILUMINACION] Intensidad de luces interiores: "
                + intensidadLuces + "%");
    }

    public int getIntensidadLuces() {
        return intensidadLuces;
    }
}