package co.edu.udistrital.cafeteriaPatronCommand.command;

import co.edu.udistrital.cafeteriaPatronCommand.dispositivos.Cafetera;

/**
 * Comando concreto que representa la orden de preparar un café.
 */
public class OrdenCafe implements ComandoPedido {

    private Cafetera cafetera;

    public OrdenCafe(Cafetera cafetera) {
        this.cafetera = cafetera;
    }

    @Override
    public void ejecutar() {
        cafetera.prepararCafe();
    }

    @Override
    public void deshacer() {
        cafetera.cancelarCafe();
    }

    @Override
    public String getDescripcion() {
        return "Cafe";
    }
}

