package interfaz;

public class CreadorMovil extends CreadorInterfaz {
    @Override
    public ComponenteUI crearComponente(TipoComponente tipo) {
        return switch (tipo) {
            case BOTON -> new BotonMinimalista();
            case CAMPO_TEXTO -> new CampoTextoMinimalista();
        };
    }
}