package impresion;

public class SectorHospital implements Runnable {
    private final String nombreSector;
    private final int primerId;

    public SectorHospital(String nombreSector, int primerId) {
        this.nombreSector = nombreSector;
        this.primerId = primerId;
    }

    @Override
    public void run() {
        GestorImpresion gestor = GestorImpresion.getInstancia();

        for (int i = 0; i < 3; i++) {
            int id = primerId + i;
            Documento documento = new Documento(
                    id,
                    "Documento-" + id,
                    nombreSector,
                    (i + 1) * 2
            );

            gestor.encolarDocumento(documento);
        }
    }
}