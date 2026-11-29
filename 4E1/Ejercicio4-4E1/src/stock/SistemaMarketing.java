package stock;

public class SistemaMarketing implements ObservadorStock {

    @Override
    public void actualizar(String nombreProducto, int stockActual, int umbralMinimo) {
        System.out.println("\n[SISTEMA DE MARKETING]");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Stock actual: " + stockActual);
        System.out.println("Umbral mínimo: " + umbralMinimo);

        if (stockActual <= 2) {
            System.out.println("Acción: Se recomienda evaluar una campaña de liquidación.");
        } else {
            System.out.println("Acción: Se recomienda supervisar el inventario y preparar una campaña.");
        }
    }
}