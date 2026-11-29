package titulos;

import java.util.Set;

public class CreadorChile extends CreadorTitulo {

    public CreadorChile() {
        super(new ContextoJurisdiccion(
                "CHL",
                "Chile",
                "Entidad registral de demostración - Chile",
                Set.of("rolPropiedad", "comuna", "notario")
        ));
    }

    @Override
    protected TituloPropiedad construirTitulo(
            String codigo, String contenido, String hash,
            String firma, String contenidoFirmado
    ) {
        return new TituloPropiedadChile(
                codigo, contenido, hash, firma, contenidoFirmado
        );
    }
}