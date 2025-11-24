package co.edu.udistrital.cafeteriaPatronCommand.dispositivos;

/**
 * Dispositivo que contiene la lógica para preparar tostadas.
 * Actúa como Receiver del patrón Command.
 */
public class Tostadora {

    public void prepararTostada() {
        System.out.println("Tostadora: preparando tostada.");
    }

    public void cancelarTostada() {
        System.out.println("Tostadora: cancelando tostada.");
    }
}
