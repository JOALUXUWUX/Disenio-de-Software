package interfaz;

public class CreadorEscritorio extends CreadorInterfaz {
    @Override
    public ComponenteUI crearComponente(TipoComponente tipo) {
        return switch (tipo) {
            case BOTON -> new BotonOscuro();
            case CAMPO_TEXTO -> new CampoTextoOscuro();
        };
    }
}