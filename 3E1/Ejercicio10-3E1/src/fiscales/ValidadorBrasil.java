package fiscales;

import java.math.BigDecimal;

public final class ValidadorBrasil implements ValidadorFiscal {
    @Override
    public void validar(ContextoFiscal contexto) throws ExcepcionFiscal {
        if (!"BRASIL".equalsIgnoreCase(contexto.getPais()))
            throw new ExcepcionFiscal("La jurisdicción no corresponde a Brasil.");

        if (!contexto.getIdentificacionEmisor().matches("\\d{14}"))
            throw new ExcepcionFiscal("El CNPJ del emisor debe contener 14 dígitos.");

        if (!contexto.getIdentificacionReceptor().matches("\\d{14}"))
            throw new ExcepcionFiscal("El CNPJ del receptor debe contener 14 dígitos.");

        if (contexto.getNombreEmisor().isBlank() || contexto.getNombreReceptor().isBlank())
            throw new ExcepcionFiscal("Los nombres del emisor y receptor son obligatorios.");

        if (contexto.getDomicilioFiscal().isBlank() || contexto.getRegimenFiscal().isBlank())
            throw new ExcepcionFiscal("Falta el domicilio o el régimen fiscal.");

        if (!"BRL".equalsIgnoreCase(contexto.getMoneda()))
            throw new ExcepcionFiscal("La moneda debe ser BRL.");

        if (contexto.getImporte().compareTo(BigDecimal.ZERO) <= 0)
            throw new ExcepcionFiscal("El importe debe ser mayor que cero.");
    }
}