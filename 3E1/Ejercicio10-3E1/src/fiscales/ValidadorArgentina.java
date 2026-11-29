package fiscales;

import java.math.BigDecimal;

public final class ValidadorArgentina implements ValidadorFiscal {
    @Override
    public void validar(ContextoFiscal contexto) throws ExcepcionFiscal {
        if (!"ARGENTINA".equalsIgnoreCase(contexto.getPais()))
            throw new ExcepcionFiscal("La jurisdicción no corresponde a Argentina.");

        if (!contexto.getIdentificacionEmisor().matches("\\d{11}"))
            throw new ExcepcionFiscal("El CUIT del emisor debe contener 11 dígitos.");

        if (!contexto.getIdentificacionReceptor().matches("\\d{11}"))
            throw new ExcepcionFiscal("El CUIT del receptor debe contener 11 dígitos.");

        if (contexto.getNombreEmisor().isBlank() || contexto.getNombreReceptor().isBlank())
            throw new ExcepcionFiscal("Los nombres del emisor y receptor son obligatorios.");

        if (contexto.getDomicilioFiscal().isBlank() || contexto.getCondicionFiscal().isBlank())
            throw new ExcepcionFiscal("Falta el domicilio o la condición fiscal.");

        if (!"ARS".equalsIgnoreCase(contexto.getMoneda()))
            throw new ExcepcionFiscal("La moneda debe ser ARS.");

        if (contexto.getImporte().compareTo(BigDecimal.ZERO) <= 0)
            throw new ExcepcionFiscal("El importe debe ser mayor que cero.");
    }
}