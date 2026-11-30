package divisas;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AlarmaLimite implements ObservadorCotizacion {
    private final Map<String, BigDecimal> limites;

    public AlarmaLimite() {
        limites = new ConcurrentHashMap<>();
    }

    public void configurarLimite(String divisa, BigDecimal limite) {
        if (divisa == null || divisa.isBlank()
                || limite == null
                || limite.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Límite inválido.");
        }

        limites.put(divisa.toUpperCase(), limite);
    }

    @Override
    public void actualizarCotizacion(Cotizacion cotizacion) {
        BigDecimal limite = limites.get(cotizacion.getDivisa());

        if (limite == null) {
            return;
        }

        if (cotizacion.getPrecioActual().compareTo(limite) >= 0) {
            System.out.println("[ALARMA] ¡ATENCION! La divisa "
                    + cotizacion.getDivisa() + " alcanzó o superó su límite.");
            System.out.println("[ALARMA] Precio actual: $"
                    + cotizacion.getPrecioActual());
            System.out.println("[ALARMA] Límite configurado: $" + limite);
        } else {
            System.out.println("[ALARMA] " + cotizacion.getDivisa()
                    + " se encuentra dentro del límite establecido.");
        }
    }
}