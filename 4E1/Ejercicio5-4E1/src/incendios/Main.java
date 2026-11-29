package incendios;

public class Main {

    public static void main(String[] args) {

        // Creación de sensores
        SensorHumo sensorPiso1 = new SensorHumo(
                "S-001", 1, "Pasillo principal"
        );

        SensorHumo sensorPiso2 = new SensorHumo(
                "S-002", 2, "Sala de servidores"
        );

        SensorHumo sensorPiso3 = new SensorHumo(
                "S-003", 3, "Sector de oficinas"
        );

        // Creación de sistemas de respuesta
        CentralAlarmas central = new CentralAlarmas();
        SistemaRociadores rociadores = new SistemaRociadores();
        ServicioConserjeria conserjeria = new ServicioConserjeria();

        // Registro de observadores
        sensorPiso1.registrarObservador(central);
        sensorPiso1.registrarObservador(rociadores);
        sensorPiso1.registrarObservador(conserjeria);

        sensorPiso2.registrarObservador(central);
        sensorPiso2.registrarObservador(rociadores);
        sensorPiso2.registrarObservador(conserjeria);

        sensorPiso3.registrarObservador(central);
        sensorPiso3.registrarObservador(conserjeria);

        // Simulación de detección
        System.out.println("==================================");
        System.out.println(" MONITOR DE SENSORES DE HUMO");
        System.out.println("==================================");

        sensorPiso1.detectarHumo();

        // Se elimina temporalmente un observador
        System.out.println("\n--- Se desconecta el sistema de rociadores del sensor S-002 ---");
        sensorPiso2.eliminarObservador(rociadores);

        sensorPiso2.detectarHumo();

        // Se registra un nuevo observador sin modificar SensorHumo
        ObservadorEmergencia registroAdicional = evento -> {
            System.out.println("\n[REGISTRO ADICIONAL]");
            System.out.println("Emergencia registrada: " + evento);
        };

        sensorPiso3.registrarObservador(registroAdicional);

        sensorPiso3.detectarHumo();

        System.out.println("\n==================================");
        System.out.println(" FIN DE LA SIMULACIÓN");
        System.out.println("==================================");
    }
}