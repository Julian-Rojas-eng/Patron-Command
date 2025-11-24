package co.edu.udistrital.cafeteriaPatronCommand.command;

/**
 * Interfaz base del patrón Command.
 * Representa una orden que puede ejecutarse o cancelarse.
 */
public interface ComandoPedido {

    /**
     * Ejecuta la acción asociada al pedido.
     */
    void ejecutar();

    /**
     * Cancela o revierte la acción del pedido antes de su preparación.
     */
    void deshacer();

    /**
     * Describe el pedido para mostrarlo en consola.
     * @return Nombre del producto solicitado.
     */
    String getDescripcion();
}

