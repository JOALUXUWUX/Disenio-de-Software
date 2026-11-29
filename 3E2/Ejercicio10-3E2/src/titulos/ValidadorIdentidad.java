package titulos;

public class ValidadorIdentidad {

    public void validar(SolicitudTitulo solicitud) {
        if (solicitud.getTitular().length() < 3) {
            throw new IllegalArgumentException("Nombre del titular inválido.");
        }

        String identificacion = solicitud.getIdentificacion();

        if (!identificacion.matches("[A-Za-z0-9.-]{6,15}")) {
            throw new IllegalArgumentException(
                    "El formato de identificación no es válido."
            );
        }
    }
}