package interfaz;

public class CreadorEscritorio extends CreadorInterfaz {

    @Override
    protected Boton crearBoton() {
        return new BotonEscritorio();
    }

    @Override
    protected Etiqueta crearEtiqueta() {
        return new EtiquetaEscritorio();
    }
}