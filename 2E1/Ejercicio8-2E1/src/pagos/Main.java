
package pagos;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PAGOS CON INYECCION DE DEPENDENCIAS ===");

        // Obtener la instancia unica
        PasarelaPago pasarela = PasarelaPago.getInstance();

        // Inyectar la misma dependencia en los componentes
        ServicioCompra servicioCompra = new ServicioCompra(pasarela);
        ProcesadorPedido procesadorPedido = new ProcesadorPedido(pasarela);

        System.out.println("\n--- VERIFICACION DE INSTANCIA COMPARTIDA ---");

        System.out.println("Ambos componentes utilizan la misma pasarela: "
                + (pasarela == PasarelaPago.getInstance()));

        System.out.println("\n--- REALIZAR COMPRA ---");
        servicioCompra.comprar("Juan", 15000);

        System.out.println("\n--- PROCESAR PEDIDO ---");
        procesadorPedido.procesarPedido("Maria", 25000);

        System.out.println("\n--- VALIDAR PAGO INCORRECTO ---");
        servicioCompra.comprar("Carlos", -500);

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}
