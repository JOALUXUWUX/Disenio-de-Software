package reportes;

import java.util.List;

public interface ExportadorReporte {
    boolean validarDatos(List<RegistroFinanciero> registros);
    void exportar(List<RegistroFinanciero> registros);
}