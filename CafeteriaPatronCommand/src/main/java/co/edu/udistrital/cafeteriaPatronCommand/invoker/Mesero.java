package co.edu.udistrital.cafeteriaPatronCommand.invoker;

import co.edu.udistrital.cafeteriaPatronCommand.command.ComandoPedido;
import java.util.ArrayList;
import java.util.List;

/**
 * Actúa como Invoker en el patrón Command.
 * El mesero almacena pedidos, permite modificar/cancelar
 * y los envía todos juntos a la cocina.
 */
public class Mesero {

    private List<ComandoPedido> pedidosPendientes = new ArrayList<>();

    /**
     * Agrega un nuevo pedido a la lista de órdenes pendientes.
     * @param pedido Pedido que el cliente solicita.
     */
    public void tomarOrden(ComandoPedido pedido) {
        pedidosPendientes.add(pedido);
        System.out.println("Mesero: se agrego el pedido -> " + pedido.getDescripcion());
    }

    /**
     * Elimina un pedido pendiente basado en su índice.
     * @param indice Posición del pedido en la lista.
     */
    public void cancelarOrden(int indice) {
        if (indice >= 0 && indice < pedidosPendientes.size()) {
            ComandoPedido pedido = pedidosPendientes.remove(indice);
            System.out.println("Mesero: cancelando pedido -> " + pedido.getDescripcion());
            pedido.deshacer();
        } else {
            System.out.println("Mesero: no existe un pedido con ese indice.");
        }
    }

    /**
     * Reemplaza un pedido por otro antes de ser enviado.
     * @param indice Índice del pedido a modificar.
     * @param nuevo Nuevo comando que reemplazará al anterior.
     */
    public void modificarOrden(int indice, ComandoPedido nuevo) {
        if (indice >= 0 && indice < pedidosPendientes.size()) {
            ComandoPedido anterior = pedidosPendientes.set(indice, nuevo);
            System.out.println("Mesero: modificando pedido \"" +
                    anterior.getDescripcion() + "\" por \"" +
                    nuevo.getDescripcion() + "\"");
        } else {
            System.out.println("Mesero: no existe un pedido con ese índice.");
        }
    }

    /**
     * Ejecuta todos los pedidos pendientes enviándolos a la cocina.
     * Después limpia la lista.
     */
    public void enviarPedidosACocina() {
        System.out.println("\nMesero: enviando pedidos a la cocina...");
        for (ComandoPedido pedido : pedidosPendientes) {
            pedido.ejecutar();
        }
        pedidosPendientes.clear();
        System.out.println("Mesero: todos los pedidos fueron enviados.\n");
    }
}
