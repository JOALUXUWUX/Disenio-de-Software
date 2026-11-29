package reportes;

import java.util.List;

public class ExportadorPDF implements ExportadorReporte {

    @Override
    public boolean validarDatos(List<RegistroFinanciero> registros) {
        if (registros == null || registros.isEmpty()) {
            System.out.println("Error PDF: no hay registros para exportar.");
            return false;
        }

        for (RegistroFinanciero registro : registros) {
            if (registro == null || registro.getConcepto() == null ||
                    registro.getConcepto().isBlank() || registro.getCategoria() == null ||
                    registro.getCategoria().isBlank() || !Double.isFinite(registro.getMonto())) {
                System.out.println("Error PDF: se encontraron datos inválidos.");
                return false;
            }
        }

        System.out.println("Validación PDF: datos correctos.");
        return true;
    }

    @Override
    public void exportar(List<RegistroFinanciero> registros) {
        System.out.println("\n========== REPORTE FINANCIERO ==========");
        System.out.println("Formato: PDF");
        System.out.println("----------------------------------------");
        System.out.printf("%-20s %-15s %12s%n", "Concepto", "Categoría", "Monto");
        System.out.println("----------------------------------------");

        for (RegistroFinanciero registro : registros) {
            System.out.printf("%-20s %-15s $%11.2f%n",
                    registro.getConcepto(),
                    registro.getCategoria(),
                    registro.getMonto());
        }

        System.out.println("========================================");
        System.out.println("Reporte PDF generado correctamente.");
    }
}