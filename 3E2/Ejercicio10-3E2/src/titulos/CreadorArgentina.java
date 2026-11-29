package titulos;

import java.util.Set;

public class CreadorArgentina extends CreadorTitulo {

    public CreadorArgentina() {
        super(new ContextoJurisdiccion(
                "ARG",
                "Argentina",
                "Entidad registral de demostración - Argentina",
                Set.of("matricula", "partida", "escribano")
        ));
    }

    @Override
    protected TituloPropiedad construirTitulo(
            String codigo, String contenido, String hash,
            String firma, String contenidoFirmado
    ) {
        return new TituloPropiedadArgentina(
                codigo, contenido, hash, firma, contenidoFirmado
        );
    }
}