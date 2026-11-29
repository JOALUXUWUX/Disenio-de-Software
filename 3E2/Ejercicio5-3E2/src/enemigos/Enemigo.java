package enemigos;

public abstract class Enemigo {

    protected int salud;
    protected int danio;
    protected double velocidad;
    protected String comportamientoTactico;

    public Enemigo(int salud, int danio, double velocidad,
                   String comportamientoTactico) {
        this.salud = salud;
        this.danio = danio;
        this.velocidad = velocidad;
        this.comportamientoTactico = comportamientoTactico;
    }

    public abstract String getTipo();

    public void mostrarInformacion() {
        System.out.println("\n===== ENEMIGO GENERADO =====");
        System.out.println("Tipo: " + getTipo());
        System.out.println("Salud: " + salud);
        System.out.println("Daño de ataque: " + danio);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Comportamiento tactico: " + comportamientoTactico);
        System.out.println("============================");
    }

    public void ejecutarTactica() {
        System.out.println(getTipo() + " ejecuta su tactica: "
                + comportamientoTactico);
    }
}