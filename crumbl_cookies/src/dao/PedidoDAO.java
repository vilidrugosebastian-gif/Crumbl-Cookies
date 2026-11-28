package dao;

import interfaces.ICrud;
import modelo.Pedido;

/**
 * Interfaz DAO para la entidad Pedido.
 * Agrega el método específico para anular pedidos.
 */
public interface PedidoDAO extends ICrud<Pedido> {

    /**
     * Anula un pedido, cambia su estado a 'ANULADO' y devuelve el stock.
     * @param idPedido El ID del pedido a anular.
     * @return true si la transacción fue exitosa.
     */
    boolean anularPedido(int idPedido);
}