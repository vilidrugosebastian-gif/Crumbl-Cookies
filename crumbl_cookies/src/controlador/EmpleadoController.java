package controlador;

import dao.EmpleadoDAO;
import dao.impl.EmpleadoDAOImpl;
import modelo.Empleado;

import java.util.List;

/**
 * Controlador para la gestión de Empleados.
 * Aplica validaciones de negocio (ej. sueldo > 0).
 */
public class EmpleadoController {

    private final EmpleadoDAO empleadoDAO;

    public EmpleadoController() {
        this.empleadoDAO = new EmpleadoDAOImpl();
    }

    public boolean registrarEmpleado(String nombre, String apellido, String dni, String telefono,
                                     String correo, String direccion, String cargo, double sueldo) {
        // Validaciones básicas
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            System.err.println("❌ El nombre y el apellido son obligatorios.");
            return false;
        }
        if (dni == null || dni.trim().isEmpty()) {
            System.err.println("❌ El DNI es obligatorio.");
            return false;
        }
        if (sueldo <= 0) {
            System.err.println("❌ El sueldo debe ser mayor a cero.");
            return false;
        }

        Empleado nuevo = new Empleado();
        nuevo.setNombre(nombre);
        nuevo.setApellido(apellido);
        nuevo.setDni(dni);
        nuevo.setTelefono(telefono);
        nuevo.setCorreo(correo);
        nuevo.setDireccion(direccion);
        nuevo.setCargo(cargo);
        nuevo.setSueldo(sueldo);

        return empleadoDAO.insertar(nuevo);
    }

    public boolean actualizarEmpleado(int id, String nombre, String apellido, String dni, String telefono,
                                      String correo, String direccion, String cargo, double sueldo) {
        if (sueldo <= 0) {
            System.err.println("❌ El sueldo debe ser mayor a cero.");
            return false;
        }

        Empleado emp = new Empleado(id, nombre, apellido, dni, telefono, correo, direccion, cargo, sueldo);
        return empleadoDAO.actualizar(emp);
    }

    public boolean eliminarEmpleado(int id) {
        return empleadoDAO.eliminar(id);
    }

    public List<Empleado> listarEmpleados() {
        return empleadoDAO.listarTodos();
    }

    public Empleado buscarEmpleado(int id) {
        return empleadoDAO.buscarPorId(id);
    }
}