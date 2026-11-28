package dao.impl;

import conexion.ConexionBD;
import dao.EmpleadoDAO;
import modelo.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para Empleado usando JDBC puro.
 */
public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Override
    public boolean insertar(Empleado empleado) {
        String sql = "INSERT INTO empleado (nombre, apellido, dni, telefono, correo, direccion, cargo, sueldo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getApellido());
            ps.setString(3, empleado.getDni());
            ps.setString(4, empleado.getTelefono());
            ps.setString(5, empleado.getCorreo());
            ps.setString(6, empleado.getDireccion());
            ps.setString(7, empleado.getCargo());
            ps.setDouble(8, empleado.getSueldo());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Empleado> listarTodos() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado ORDER BY id_empleado ASC";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearEmpleado(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar empleados: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Empleado empleado) {
        String sql = "UPDATE empleado SET nombre=?, apellido=?, dni=?, telefono=?, correo=?, direccion=?, cargo=?, sueldo=? WHERE id_empleado=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getApellido());
            ps.setString(3, empleado.getDni());
            ps.setString(4, empleado.getTelefono());
            ps.setString(5, empleado.getCorreo());
            ps.setString(6, empleado.getDireccion());
            ps.setString(7, empleado.getCargo());
            ps.setDouble(8, empleado.getSueldo());
            ps.setInt(9, empleado.getId()); // ID para el WHERE

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM empleado WHERE id_empleado=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Empleado buscarPorId(int id) {
        String sql = "SELECT * FROM empleado WHERE id_empleado=?";
        Empleado empleado = null;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    empleado = mapearEmpleado(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar empleado por ID: " + e.getMessage());
        }
        return empleado;
    }

    /**
     * Convierte una fila del ResultSet en un objeto Empleado.
     */
    private Empleado mapearEmpleado(ResultSet rs) throws SQLException {
        Empleado emp = new Empleado();
        emp.setId(rs.getInt("id_empleado"));
        emp.setNombre(rs.getString("nombre"));
        emp.setApellido(rs.getString("apellido"));
        emp.setDni(rs.getString("dni"));
        emp.setTelefono(rs.getString("telefono"));
        emp.setCorreo(rs.getString("correo"));
        emp.setDireccion(rs.getString("direccion"));
        emp.setCargo(rs.getString("cargo"));
        emp.setSueldo(rs.getDouble("sueldo"));
        return emp;
    }
}