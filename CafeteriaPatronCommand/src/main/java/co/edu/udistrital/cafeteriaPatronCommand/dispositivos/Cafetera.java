package co.edu.udistrital.cafeteriaPatronCommand.dispositivos;

/**
 * Dispositivo que contiene la lógica para preparar café.
 * Actúa como Receiver del patrón Command.
 */
public class Cafetera {

    public void prepararCafe() {
        System.out.println("Cafetera: preparando cafe.");
    }

    public void cancelarCafe() {
        System.out.println("Cafetera: cancelando cafe.");
    }
}
