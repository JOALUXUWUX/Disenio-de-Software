package fiscales;

import java.math.BigDecimal;

public final class ValidadorChile implements ValidadorFiscal {
    @Override
    public void validar(ContextoFiscal contexto) throws ExcepcionFiscal {
        if (!"CHILE".equalsIgnoreCase(contexto.getPais()))
            throw new ExcepcionFiscal("La jurisdicción no corresponde a Chile.");

        if (!validarRUT(contexto.getIdentificacionEmisor()))
            throw new ExcepcionFiscal("El RUT del emisor no tiene un formato válido.");

        if (!validarRUT(contexto.getIdentificacionReceptor()))
            throw new ExcepcionFiscal("El RUT del receptor no tiene un formato válido.");

        if (contexto.getNombreEmisor().isBlank() || contexto.getNombreReceptor().isBlank())
            throw new ExcepcionFiscal("Los nombres del emisor y receptor son obligatorios.");

        if (contexto.getDomicilioFiscal().isBlank() || contexto.getActividadEconomica().isBlank())
            throw new ExcepcionFiscal("Falta el domicilio o la actividad económica.");

        if (!"CLP".equalsIgnoreCase(contexto.getMoneda()))
            throw new ExcepcionFiscal("La moneda debe ser CLP.");

        if (contexto.getImporte().compareTo(BigDecimal.ZERO) <= 0)
            throw new ExcepcionFiscal("El importe debe ser mayor que cero.");
    }

    private boolean validarRUT(String rut) {
        String normalizado = rut.replace(".", "").replace("-", "").toUpperCase();
        return normalizado.matches("\\d{7,8}[0-9K]");
    }
}