package reportes;

import java.util.List;

public class ExportadorCSV implements ExportadorReporte {

    @Override
    public boolean validarDatos(List<RegistroFinanciero> registros) {
        if (registros == null || registros.isEmpty()) {
            System.out.println("Error CSV: no hay registros para exportar.");
            return false;
        }

        for (RegistroFinanciero registro : registros) {
            if (registro == null || registro.getConcepto() == null ||
                    registro.getConcepto().isBlank() || registro.getCategoria() == null ||
                    registro.getCategoria().isBlank() || !Double.isFinite(registro.getMonto())) {
                System.out.println("Error CSV: se encontraron datos inválidos.");
                return false;
            }
        }

        System.out.println("Validación CSV: datos correctos.");
        return true;
    }

    @Override
    public void exportar(List<RegistroFinanciero> registros) {
        System.out.println("\n=== REPORTE FINANCIERO CSV ===");
        System.out.println("Concepto,Categoria,Monto");

        for (RegistroFinanciero registro : registros) {
            String concepto = registro.getConcepto().replace("\"", "\"\"");
            String categoria = registro.getCategoria().replace("\"", "\"\"");

            System.out.printf("\"%s\",\"%s\",%.2f%n",
                    concepto, categoria, registro.getMonto());
        }

        System.out.println("Reporte CSV generado correctamente.");
    }
}