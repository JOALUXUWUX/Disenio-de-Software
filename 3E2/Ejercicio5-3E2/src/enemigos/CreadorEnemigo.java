package enemigos;

public abstract class CreadorEnemigo {

    public abstract Enemigo crearEnemigo();

    public void generarEnemigo() {
        Enemigo enemigo = crearEnemigo();
        enemigo.mostrarInformacion();
        enemigo.ejecutarTactica();
    }
}