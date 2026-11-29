package facturas;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.text.Normalizer;

public class GeneradorFacturaPDF implements GeneradorComprobante {

    @Override
    public void generar(DatosComprobante datos) {
        BigDecimal subtotal = datos.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(datos.getCantidad()));

        BigDecimal impuesto = subtotal
                .multiply(datos.getPorcentajeImpuesto())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        BigDecimal total = subtotal.add(impuesto);

        List<String> lineas = new ArrayList<>();

        lineas.add("FACTURA COMERCIAL");
        lineas.add("----------------------------------------");
        lineas.add("Producto: " + datos.getProducto());
        lineas.add("Cantidad: " + datos.getCantidad());
        lineas.add("Precio unitario: " + formatear(datos.getPrecioUnitario()));
        lineas.add("Subtotal: " + formatear(subtotal));
        lineas.add("Impuesto (" + datos.getPorcentajeImpuesto() + "%): "
                + formatear(impuesto));
        lineas.add("----------------------------------------");
        lineas.add("TOTAL: " + formatear(total));
        lineas.add("Gracias por su compra.");

        try {
            generarArchivoPDF(lineas);
            System.out.println("\nFactura PDF generada correctamente.");
            System.out.println("Archivo: " + Path.of("Factura.pdf").toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error al generar el PDF: " + e.getMessage());
        }
    }

    private String formatear(BigDecimal importe) {
        DecimalFormatSymbols simbolos =
                new DecimalFormatSymbols(Locale.forLanguageTag("es-AR"));

        DecimalFormat formato = new DecimalFormat("#,##0.00", simbolos);
        return "$" + formato.format(importe);
    }

    private void generarArchivoPDF(List<String> lineas) throws IOException {
        StringBuilder contenido = new StringBuilder();

        for (int i = 0; i < lineas.size(); i++) {
            int posicionY = 780 - (i * 30);

            String texto = normalizar(lineas.get(i));
            texto = texto.replace("\\", "\\\\")
                    .replace("(", "\\(")
                    .replace(")", "\\)");

            contenido.append("BT /F1 12 Tf 50 ")
                    .append(posicionY)
                    .append(" Td (")
                    .append(texto)
                    .append(") Tj ET\n");
        }

        String stream = contenido.toString();

        String[] objetos = {
                "<< /Type /Catalog /Pages 2 0 R >>",
                "<< /Type /Pages /Kids [3 0 R] /Count 1 >>",
                "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                        + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>",
                "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>",
                "<< /Length " + stream.length() + " >>\nstream\n"
                        + stream + "endstream"
        };

        StringBuilder pdf = new StringBuilder("%PDF-1.4\n");
        int[] posiciones = new int[objetos.length + 1];

        for (int i = 0; i < objetos.length; i++) {
            posiciones[i + 1] = pdf.length();

            pdf.append(i + 1)
                    .append(" 0 obj\n")
                    .append(objetos[i])
                    .append("\nendobj\n");
        }

        int inicioXref = pdf.length();

        pdf.append("xref\n0 ")
                .append(objetos.length + 1)
                .append("\n0000000000 65535 f \n");

        for (int i = 1; i < posiciones.length; i++) {
            pdf.append(String.format(Locale.ROOT, "%010d 00000 n \n",
                    posiciones[i]));
        }

        pdf.append("trailer\n<< /Size ")
                .append(objetos.length + 1)
                .append(" /Root 1 0 R >>\n")
                .append("startxref\n")
                .append(inicioXref)
                .append("\n%%EOF");

        Files.write(
                Path.of("Factura.pdf"),
                pdf.toString().getBytes(StandardCharsets.ISO_8859_1)
        );
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }
}