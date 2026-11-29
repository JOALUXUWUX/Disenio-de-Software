package titulos;

import java.util.Map;

public class ValidadorLegal {

    public void validar(SolicitudTitulo solicitud,
                        ContextoJurisdiccion contexto) {

        if (!solicitud.getJurisdiccion().equals(contexto.getCodigo())) {
            throw new IllegalArgumentException(
                    "La jurisdicción de la solicitud no coincide con el contexto."
            );
        }

        Map<String, String> datos = solicitud.getDatosLegales();

        for (String requisito : contexto.getRequisitosObligatorios()) {
            String valor = datos.get(requisito);

            if (valor == null || valor.isBlank()) {
                throw new IllegalArgumentException(
                        "Falta el requisito legal obligatorio: " + requisito
                );
            }
        }

        if (solicitud.getPropiedad().isBlank()
                || solicitud.getUbicacion().isBlank()) {
            throw new IllegalArgumentException(
                    "Los datos de la propiedad están incompletos."
            );
        }
    }
}