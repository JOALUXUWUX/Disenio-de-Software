package alertas;

public class AlertaConsola implements CanalAlerta {

    @Override
    public void enviarAlerta(String mensaje) {
        System.out.println("\n========== ALERTA DEL SISTEMA ==========");
        System.out.println(mensaje);
        System.out.println("========================================");
    }
}