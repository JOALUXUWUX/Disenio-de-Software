package stock;

public class DepartamentoCompras implements ObservadorStock {

    @Override
    public void actualizar(String nombreProducto, int stockActual, int umbralMinimo) {
        System.out.println("\n[DEPARTAMENTO DE COMPRAS]");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Stock actual: " + stockActual);
        System.out.println("Umbral mínimo: " + umbralMinimo);
        System.out.println("Acción: Se solicita iniciar el proceso de reabastecimiento.");
    }
}