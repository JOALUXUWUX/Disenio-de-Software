package facturas;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class GeneradorTicket implements GeneradorComprobante {

    @Override
    public void generar(DatosComprobante datos) {
        BigDecimal subtotal = datos.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(datos.getCantidad()));

        BigDecimal impuesto = subtotal
                .multiply(datos.getPorcentajeImpuesto())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        BigDecimal total = subtotal.add(impuesto);

        System.out.println("\n========== TICKET DE CAJA ==========");
        System.out.println(datos.getProducto() + " x" + datos.getCantidad());
        System.out.println("------------------------------------");
        System.out.println("Precio unitario: " + formatear(datos.getPrecioUnitario()));
        System.out.println("Subtotal: " + formatear(subtotal));
        System.out.println("Impuestos (" + datos.getPorcentajeImpuesto()
                + "%): " + formatear(impuesto));
        System.out.println("------------------------------------");
        System.out.println("TOTAL: " + formatear(total));
        System.out.println("¡Gracias por su compra!");
        System.out.println("====================================");
    }

    private String formatear(BigDecimal importe) {
        DecimalFormatSymbols simbolos =
                new DecimalFormatSymbols(Locale.forLanguageTag("es-AR"));

        DecimalFormat formato = new DecimalFormat("#,##0.00", simbolos);
        return "$" + formato.format(importe);
    }
}