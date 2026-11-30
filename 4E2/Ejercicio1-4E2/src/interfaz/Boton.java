package interfaz;

import java.util.concurrent.CopyOnWriteArrayList;

public class Boton {
    private final String texto;
    private final CopyOnWriteArrayList<OyenteBoton> oyentes;

    public Boton(String texto) {
        this.texto = texto;
        this.oyentes = new CopyOnWriteArrayList<>();
    }

    public void agregarOyente(OyenteBoton oyente) {
        if (oyente != null) {
            oyentes.addIfAbsent(oyente);
        }
    }

    public void eliminarOyente(OyenteBoton oyente) {
        oyentes.remove(oyente);
    }

    public void hacerClic() {
        System.out.println("\nSe hizo clic en el botón: " + texto);

        for (OyenteBoton oyente : oyentes) {
            oyente.alHacerClic();
        }
    }
}