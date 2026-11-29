package interfaz;

public class CreadorMovil extends CreadorInterfaz {

    @Override
    protected Boton crearBoton() {
        return new BotonMovil();
    }

    @Override
    protected Etiqueta crearEtiqueta() {
        return new EtiquetaMovil();
    }
}