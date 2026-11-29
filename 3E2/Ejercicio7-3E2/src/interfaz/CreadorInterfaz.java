package interfaz;

public abstract class CreadorInterfaz {

    protected abstract Boton crearBoton();

    protected abstract Etiqueta crearEtiqueta();

    public Boton obtenerBoton() {
        return crearBoton();
    }

    public Etiqueta obtenerEtiqueta() {
        return crearEtiqueta();
    }

    public void mostrarInterfaz() {
        System.out.println("\n--- COMPONENTES DE INTERFAZ ---");

        Etiqueta etiqueta = crearEtiqueta();
        Boton boton = crearBoton();

        etiqueta.renderizar();
        System.out.println();
        boton.renderizar();
    }
}