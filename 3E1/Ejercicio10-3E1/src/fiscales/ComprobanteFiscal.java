package fiscales;

import java.math.BigDecimal;

public interface ComprobanteFiscal {
    String getPais();
    String getCodigoAutorizacion();
    String getSelloDigital();
    BigDecimal getImporte();
    void mostrar();
}