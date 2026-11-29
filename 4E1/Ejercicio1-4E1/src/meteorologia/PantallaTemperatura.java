package meteorologia;

public class PantallaTemperatura implements Observador {
    private final String nombre;

    public PantallaTemperatura(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la pantalla no puede estar vacío.");
        }

        this.nombre = nombre;
    }

    @Override
    public void actualizar(double temperatura) {
        System.out.println("[" + nombre + "] Temperatura actualizada: " + temperatura + " °C");
    }
}