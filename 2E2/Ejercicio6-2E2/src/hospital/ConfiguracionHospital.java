
package hospital;

import java.time.LocalTime;

public class ConfiguracionHospital {
    private static ConfiguracionHospital instancia;

    private String nombreHospital;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private int duracionTurnos;

    private ConfiguracionHospital() {
        nombreHospital = "Hospital Central";
        horarioApertura = LocalTime.of(8, 0);
        horarioCierre = LocalTime.of(18, 0);
        duracionTurnos = 30;
    }

    public static synchronized ConfiguracionHospital getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionHospital();
            System.out.println("Se creó la configuración del hospital.");
        }
        return instancia;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public LocalTime getHorarioApertura() {
        return horarioApertura;
    }

    public LocalTime getHorarioCierre() {
        return horarioCierre;
    }

    public int getDuracionTurnos() {
        return duracionTurnos;
    }

    public void setNombreHospital(String nombreHospital) {
        if (nombreHospital == null || nombreHospital.isBlank()) {
            System.out.println("Error: el nombre del hospital no puede estar vacío.");
            return;
        }
        this.nombreHospital = nombreHospital;
    }

    public void setHorarioApertura(LocalTime horarioApertura) {
        if (horarioApertura == null || !horarioApertura.isBefore(horarioCierre)) {
            System.out.println("Error: la apertura debe ser anterior al cierre.");
            return;
        }
        this.horarioApertura = horarioApertura;
    }

    public void setHorarioCierre(LocalTime horarioCierre) {
        if (horarioCierre == null || !horarioCierre.isAfter(horarioApertura)) {
            System.out.println("Error: el cierre debe ser posterior a la apertura.");
            return;
        }
        this.horarioCierre = horarioCierre;
    }

    public void setDuracionTurnos(int duracionTurnos) {
        if (duracionTurnos <= 0) {
            System.out.println("Error: la duración de los turnos debe ser positiva.");
            return;
        }
        this.duracionTurnos = duracionTurnos;
    }

    public void mostrarConfiguracion() {
        System.out.println("\n===== CONFIGURACIÓN DEL HOSPITAL =====");
        System.out.println("Nombre: " + nombreHospital);
        System.out.println("Horario: " + horarioApertura + " - " + horarioCierre);
        System.out.println("Duración de turnos: " + duracionTurnos + " minutos");
        System.out.println("======================================\n");
    }
}
