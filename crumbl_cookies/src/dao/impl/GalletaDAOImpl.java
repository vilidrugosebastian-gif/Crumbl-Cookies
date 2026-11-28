package dao.impl;

import conexion.ConexionBD;
import dao.GalletaDAO;
import modelo.Galleta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GalletaDAOImpl implements GalletaDAO {

    @Override
    public boolean insertar(Galleta galleta) {
        String sql = "INSERT INTO galleta (nombre, sabor, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, galleta.getNombre());
            ps.setString(2, galleta.getSabor());
            ps.setDouble(3, galleta.getPrecio());
            ps.setInt(4, galleta.getStock());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar galleta: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Galleta> listarTodos() {
        List<Galleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM galleta ORDER BY id_galleta ASC";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearGalleta(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar galletas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Galleta galleta) {
        String sql = "UPDATE galleta SET nombre=?, sabor=?, precio=?, stock=? WHERE id_galleta=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, galleta.getNombre());
            ps.setString(2, galleta.getSabor());
            ps.setDouble(3, galleta.getPrecio());
            ps.setInt(4, galleta.getStock());
            ps.setInt(5, galleta.getIdGalleta()); // ID para el WHERE

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar galleta: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM galleta WHERE id_galleta=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar galleta (puede que tenga pedidos asociados): " + e.getMessage());
            return false;
        }
    }

    @Override
    public Galleta buscarPorId(int id) {
        String sql = "SELECT * FROM galleta WHERE id_galleta=?";
        Galleta galleta = null;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    galleta = mapearGalleta(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar galleta por ID: " + e.getMessage());
        }
        return galleta;
    }

    /**
     * Convierte una fila del ResultSet en un objeto Galleta.
     */
    private Galleta mapearGalleta(ResultSet rs) throws SQLException {
        Galleta g = new Galleta();
        g.setIdGalleta(rs.getInt("id_galleta"));
        g.setNombre(rs.getString("nombre"));
        g.setSabor(rs.getString("sabor"));
        g.setPrecio(rs.getDouble("precio"));
        g.setStock(rs.getInt("stock"));
        return g;
    }
}