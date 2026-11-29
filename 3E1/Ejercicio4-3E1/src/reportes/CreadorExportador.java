package reportes;

import java.util.List;

public abstract class CreadorExportador {

    public abstract ExportadorReporte crearExportador();

    public final void generarReporte(List<RegistroFinanciero> registros) {
        ExportadorReporte exportador = crearExportador();

        System.out.println("\nIniciando proceso de exportación...");

        if (exportador.validarDatos(registros)) {
            exportador.exportar(registros);
        } else {
            System.out.println("No se pudo generar el reporte.");
        }
    }
}