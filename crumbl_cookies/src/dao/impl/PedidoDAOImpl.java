package dao.impl;

import conexion.ConexionBD;
import dao.PedidoDAO;
import modelo.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para Pedido.
 * INCLUYE TRANSACCIONES (setAutoCommit(false)) para manejar el stock.
 */
public class PedidoDAOImpl implements PedidoDAO {

    @Override
    public boolean insertar(Pedido pedido) {
        Connection con = null;
        PreparedStatement psPedido = null;
        PreparedStatement psStock = null;
        PreparedStatement psVerificar = null;
        ResultSet rs = null;

        try {
            con = ConexionBD.getConexion();
            // 🔥 INICIO DE LA TRANSACCIÓN 🔥
            con.setAutoCommit(false);

            // 1. Verificar que haya stock suficiente (con bloqueo FOR UPDATE para evitar concurrencia)
            String sqlVerificar = "SELECT stock FROM galleta WHERE id_galleta = ? FOR UPDATE";
            psVerificar = con.prepareStatement(sqlVerificar);
            psVerificar.setInt(1, pedido.getIdGalleta());
            rs = psVerificar.executeQuery();

            if (rs.next()) {
                int stockActual = rs.getInt("stock");
                if (stockActual < pedido.getCantidad()) {
                    System.err.println("❌ No hay stock suficiente. Stock actual: " + stockActual);
                    con.rollback(); // Cancelamos todo
                    return false;
                }
            } else {
                System.err.println("❌ La galleta no existe.");
                con.rollback();
                return false;
            }

            // 2. Insertar el pedido
            String sqlPedido = "INSERT INTO pedido (id_cliente, id_galleta, cantidad, subtotal, descuento, total, tipo_entrega, direccion, costo_delivery, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            psPedido = con.prepareStatement(sqlPedido);
            psPedido.setInt(1, pedido.getIdCliente());
            psPedido.setInt(2, pedido.getIdGalleta());
            psPedido.setInt(3, pedido.getCantidad());
            psPedido.setDouble(4, pedido.getSubtotal());
            psPedido.setDouble(5, pedido.getDescuento());
            psPedido.setDouble(6, pedido.getTotal());
            psPedido.setString(7, pedido.getTipoEntrega());
            psPedido.setString(8, pedido.getDireccion());
            psPedido.setDouble(9, pedido.getCostoDelivery());
            psPedido.setString(10, "COMPLETADO"); // Estado inicial
            psPedido.executeUpdate();

            // 3. Descontar el stock
            String sqlStock = "UPDATE galleta SET stock = stock - ? WHERE id_galleta = ?";
            psStock = con.prepareStatement(sqlStock);
            psStock.setInt(1, pedido.getCantidad());
            psStock.setInt(2, pedido.getIdGalleta());
            psStock.executeUpdate();

            // 🔥 SI LLEGAMOS AQUÍ, TODO SALIÓ BIEN. CONFIRMAMOS LA TRANSACCIÓN 🔥
            con.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error en la transacción de insertar pedido: " + e.getMessage());
            if (con != null) {
                try {
                    con.rollback(); // Si algo falla, deshacemos todo
                    System.err.println("🔄 Transacción revertida (Rollback).");
                } catch (SQLException ex) {
                    System.err.println("Error al hacer rollback: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            // Cerramos los recursos manualmente (porque no usamos try-with-resources aquí para manejar la transacción)
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (psVerificar != null) psVerificar.close(); } catch (SQLException e) {}
            try { if (psPedido != null) psPedido.close(); } catch (SQLException e) {}
            try { if (psStock != null) psStock.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
    }

    @Override
    public List<Pedido> listarTodos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido ORDER BY id_pedido DESC";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPedido(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar pedidos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Pedido pedido) {
        // En un POS real, los pedidos no se actualizan, se anulan y se crea uno nuevo.
        // Pero implementamos el método para cumplir con la interfaz ICrud.
        String sql = "UPDATE pedido SET id_cliente=?, id_galleta=?, cantidad=?, subtotal=?, descuento=?, total=?, tipo_entrega=?, direccion=?, costo_delivery=? WHERE id_pedido=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pedido.getIdCliente());
            ps.setInt(2, pedido.getIdGalleta());
            ps.setInt(3, pedido.getCantidad());
            ps.setDouble(4, pedido.getSubtotal());
            ps.setDouble(5, pedido.getDescuento());
            ps.setDouble(6, pedido.getTotal());
            ps.setString(7, pedido.getTipoEntrega());
            ps.setString(8, pedido.getDireccion());
            ps.setDouble(9, pedido.getCostoDelivery());
            ps.setInt(10, pedido.getIdPedido());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar pedido: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        // En un POS los pedidos no se borran, pero cumplimos con la interfaz.
        String sql = "DELETE FROM pedido WHERE id_pedido=?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar pedido: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Pedido buscarPorId(int id) {
        String sql = "SELECT * FROM pedido WHERE id_pedido=?";
        Pedido pedido = null;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pedido = mapearPedido(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar pedido: " + e.getMessage());
        }
        return pedido;
    }

    @Override
    public boolean anularPedido(int idPedido) {
        Connection con = null;
        PreparedStatement psPedido = null;
        PreparedStatement psStock = null;

        try {
            con = ConexionBD.getConexion();
            // 🔥 INICIO DE LA TRANSACCIÓN 🔥
            con.setAutoCommit(false);

            // 1. Obtener los datos del pedido para saber cuánto stock devolver
            Pedido pedido = buscarPorId(idPedido);
            if (pedido == null || pedido.getEstado().equals("ANULADO")) {
                System.err.println("❌ El pedido no existe o ya está anulado.");
                con.rollback();
                return false;
            }

            // 2. Cambiar el estado del pedido a ANULADO
            String sqlPedido = "UPDATE pedido SET estado = 'ANULADO' WHERE id_pedido = ?";
            psPedido = con.prepareStatement(sqlPedido);
            psPedido.setInt(1, idPedido);
            psPedido.executeUpdate();

            // 3. Devolver el stock a la galleta
            String sqlStock = "UPDATE galleta SET stock = stock + ? WHERE id_galleta = ?";
            psStock = con.prepareStatement(sqlStock);
            psStock.setInt(1, pedido.getCantidad());
            psStock.setInt(2, pedido.getIdGalleta());
            psStock.executeUpdate();

            // 🔥 CONFIRMAMOS LA TRANSACCIÓN 🔥
            con.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error al anular pedido: " + e.getMessage());
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {}
            }
            return false;
        } finally {
            try { if (psPedido != null) psPedido.close(); } catch (SQLException e) {}
            try { if (psStock != null) psStock.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
    }

    private Pedido mapearPedido(ResultSet rs) throws SQLException {
        Pedido p = new Pedido();
        p.setIdPedido(rs.getInt("id_pedido"));
        p.setIdCliente(rs.getInt("id_cliente"));
        p.setIdGalleta(rs.getInt("id_galleta"));
        p.setCantidad(rs.getInt("cantidad"));
        p.setSubtotal(rs.getDouble("subtotal"));
        p.setDescuento(rs.getDouble("descuento"));
        p.setTotal(rs.getDouble("total"));
        p.setTipoEntrega(rs.getString("tipo_entrega"));
        p.setDireccion(rs.getString("direccion"));
        p.setCostoDelivery(rs.getDouble("costo_delivery"));
        p.setEstado(rs.getString("estado"));

        Timestamp ts = rs.getTimestamp("fecha");
        if (ts != null) {
            p.setFecha(ts.toLocalDateTime());
        }
        return p;
    }
}