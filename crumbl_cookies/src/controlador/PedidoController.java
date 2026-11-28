package controlador;

import dao.PedidoDAO;
import dao.impl.PedidoDAOImpl;
import modelo.Galleta;
import modelo.Pedido;

import java.util.List;

/**
 * Controlador para la gestión de Pedidos.
 * Aplica las reglas de negocio: descuento del 10%, delivery y verificación de stock.
 */
public class PedidoController {

    private final PedidoDAO pedidoDAO;
    private final GalletaController galletaController;

    public PedidoController() {
        this.pedidoDAO = new PedidoDAOImpl();
        // Instanciamos el controlador de galletas para consultar precios y stock
        this.galletaController = new GalletaController();
    }

    /**
     * Registra un nuevo pedido aplicando todas las reglas de negocio.
     *
     * @param idCliente El ID del cliente.
     * @param idGalleta El ID de la galleta.
     * @param cantidad La cantidad de galletas a comprar.
     * @param tipoEntrega "TIENDA" o "DELIVERY".
     * @param direccion La dirección de entrega (puede ser null si es TIENDA).
     * @param costoDelivery El costo del envío (0.0 si es TIENDA).
     * @return true si el pedido se registró con éxito.
     */
    public boolean registrarPedido(int idCliente, int idGalleta, int cantidad,
                                   String tipoEntrega, String direccion, double costoDelivery) {

        // 1. Validaciones básicas
        if (cantidad <= 0) {
            System.err.println("❌ La cantidad debe ser mayor a cero.");
            return false;
        }

        // 2. Obtener la galleta (usando la caché del GalletaController)
        Galleta galleta = galletaController.buscarGalleta(idGalleta);
        if (galleta == null) {
            System.err.println("❌ La galleta seleccionada no existe.");
            return false;
        }

        // 3. Verificar stock (Regla de negocio)
        if (galleta.getStock() < cantidad) {
            System.err.println("❌ Stock insuficiente. Solo quedan " + galleta.getStock() + " unidades.");
            return false;
        }

        // 4. Crear el objeto Pedido y calcular montos
        Pedido pedido = new Pedido();
        pedido.setIdCliente(idCliente);
        pedido.setIdGalleta(idGalleta);
        pedido.setCantidad(cantidad);
        pedido.setTipoEntrega(tipoEntrega);
        pedido.setDireccion(direccion);
        pedido.setCostoDelivery(costoDelivery);

        // Calcular subtotal (precio unitario * cantidad)
        double subtotal = galleta.getPrecio() * cantidad;
        pedido.setSubtotal(subtotal);

        // Calcular descuento y total llamando al método de la interfaz IVendible (POO puro)
        // OJO: El método calcularTotal() en Pedido ya hace la matemática.
        double total = pedido.calcularTotal();
        pedido.setTotal(total);

        // El descuento aplicado lo calculamos para guardarlo en la BD
        double descuentoAplicado = subtotal - (total - costoDelivery);
        pedido.setDescuento(descuentoAplicado);

        // 5. Llamar al DAO transaccional
        boolean exito = pedidoDAO.insertar(pedido);

        if (exito) {
            // Si el pedido se guardó, actualizamos la caché de galletas
            // porque el stock acaba de cambiar en la base de datos.
            galletaController.actualizarCache();
            System.out.println("✅ Pedido registrado con éxito.");
        }

        return exito;
    }

    /**
     * Anula un pedido y devuelve el stock a la galleta.
     */
    public boolean anularPedido(int idPedido) {
        boolean exito = pedidoDAO.anularPedido(idPedido);

        if (exito) {
            // Refrescamos la caché porque el stock ha aumentado
            galletaController.actualizarCache();
            System.out.println("✅ Pedido anulado y stock devuelto.");
        }
        return exito;
    }

    /**
     * Lista todos los pedidos.
     */
    public List<Pedido> listarPedidos() {
        return pedidoDAO.listarTodos();
    }

    /**
     * Busca un pedido por su ID.
     */
    public Pedido buscarPedido(int id) {
        return pedidoDAO.buscarPorId(id);
    }
}