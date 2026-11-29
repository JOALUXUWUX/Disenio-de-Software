package incendios;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EventoEmergencia {
    private final String idSensor;
    private final int piso;
    private final String zona;
    private final String tipoEvento;
    private final LocalDateTime fechaHora;

    public EventoEmergencia(String idSensor, int piso, String zona, String tipoEvento) {
        this.idSensor = idSensor;
        this.piso = piso;
        this.zona = zona;
        this.tipoEvento = tipoEvento;
        this.fechaHora = LocalDateTime.now();
    }

    public String getIdSensor() {
        return idSensor;
    }

    public int getPiso() {
        return piso;
    }

    public String getZona() {
        return zona;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "Sensor: " + idSensor +
                " | Piso: " + piso +
                " | Zona: " + zona +
                " | Evento: " + tipoEvento +
                " | Fecha: " + fechaHora.format(formato);
    }
}