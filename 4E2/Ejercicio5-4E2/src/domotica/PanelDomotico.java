package domotica;

public class PanelDomotico implements ObservadorLuminosidad {
    @Override
    public void actualizarLuminosidad(int nivelLuminosidad) {
        System.out.println("[PANEL DOMOTICO] Actualización recibida.");
        System.out.println("[PANEL DOMOTICO] Nivel exterior: " + nivelLuminosidad + "%");
    }
}