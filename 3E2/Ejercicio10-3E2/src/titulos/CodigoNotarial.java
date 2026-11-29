package titulos;

import java.time.Year;
import java.util.concurrent.atomic.AtomicLong;

public class CodigoNotarial {
    private final AtomicLong contador = new AtomicLong(0);

    public String generar(String jurisdiccion) {
        long numero = contador.incrementAndGet();

        return "NOT-" + jurisdiccion.toUpperCase()
                + "-" + Year.now()
                + "-" + String.format("%06d", numero);
    }
}