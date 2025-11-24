package co.edu.udistrital.cafeteriaPatronCommand.app;

import co.edu.udistrital.cafeteriaPatronCommand.command.*;
import co.edu.udistrital.cafeteriaPatronCommand.dispositivos.*;
import co.edu.udistrital.cafeteriaPatronCommand.invoker.Mesero;

/**
 * Clase principal que simula un sistema de pedidos en una cafetería
 * utilizando el patrón de diseño Command.
 */
public class Main{

    public static void main(String[] args) {

        // Receptores (dispositivos)
        Cafetera cafetera = new Cafetera();
        Tostadora tostadora = new Tostadora();
        Exprimidor exprimidor = new Exprimidor();

        // Invoker
        Mesero mesero = new Mesero();

        // Pedidos (Commands)
        ComandoPedido orden1 = new OrdenCafe(cafetera);
        ComandoPedido orden2 = new OrdenTostada(tostadora);
        ComandoPedido orden3 = new OrdenJugo(exprimidor);

        // Toma de pedidos
        mesero.tomarOrden(orden1);
        mesero.tomarOrden(orden2);
        mesero.tomarOrden(orden3);

        // Cancelación
        mesero.cancelarOrden(1);

        // Modificación
        ComandoPedido nuevaOrden = new OrdenJugo(exprimidor);
        mesero.modificarOrden(0, nuevaOrden);

        // Envío a cocina
        mesero.enviarPedidosACocina();
    }
}
