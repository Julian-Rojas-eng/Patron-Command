package co.edu.udistrital.cafeteriaPatronCommand.dispositivos;

/**
 * Dispositivo que contiene la lógica para preparar jugos.
 * Actúa como Receiver del patrón Command.
 */
public class Exprimidor {

    public void prepararJugo() {
        System.out.println("Exprimidor: preparando jugo de naranja.");
    }

    public void cancelarJugo() {
        System.out.println("Exprimidor: cancelando jugo de naranja.");
    }
}

