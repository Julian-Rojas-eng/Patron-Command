package co.edu.udistrital.cafeteriaPatronCommand.command;

import co.edu.udistrital.cafeteriaPatronCommand.dispositivos.Exprimidor;

/**
 * Comando concreto que representa la orden de preparar un jugo.
 */
public class OrdenJugo implements ComandoPedido {

    private Exprimidor exprimidor;

    public OrdenJugo(Exprimidor exprimidor) {
        this.exprimidor = exprimidor;
    }

    @Override
    public void ejecutar() {
        exprimidor.prepararJugo();
    }

    @Override
    public void deshacer() {
        exprimidor.cancelarJugo();
    }

    @Override
    public String getDescripcion() {
        return "Jugo de naranja";
    }
}

