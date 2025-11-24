package co.edu.udistrital.cafeteriaPatronCommand.command;

import co.edu.udistrital.cafeteriaPatronCommand.dispositivos.Tostadora;

/**
 * Comando concreto que representa la orden de preparar una tostada.
 */
public class OrdenTostada implements ComandoPedido {

    private Tostadora tostadora;

    public OrdenTostada(Tostadora tostadora) {
        this.tostadora = tostadora;
    }

    @Override
    public void ejecutar() {
        tostadora.prepararTostada();
    }

    @Override
    public void deshacer() {
        tostadora.cancelarTostada();
    }

    @Override
    public String getDescripcion() {
        return "Tostada";
    }
}
