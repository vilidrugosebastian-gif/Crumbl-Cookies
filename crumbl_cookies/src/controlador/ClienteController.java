package controlador;

import dao.ClienteDAO;
import dao.impl.ClienteDAOImpl;
import modelo.Cliente;

import java.util.List;

/**
 * Controlador para la gestión de Clientes.
 * Aplica validaciones básicas antes de llamar al DAO.
 */
public class ClienteController {

    private final ClienteDAO clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAOImpl();
    }

    public boolean registrarCliente(String nombre, String apellido, String telefono,
                                    String correo, String genero, String alergias) {
        // Validaciones básicas
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            System.err.println("❌ El nombre y el apellido son obligatorios.");
            return false;
        }

        Cliente nuevo = new Cliente();
        nuevo.setNombre(nombre);
        nuevo.setApellido(apellido);
        nuevo.setTelefono(telefono);
        nuevo.setCorreo(correo);
        nuevo.setGenero(genero);
        nuevo.setAlergias(alergias);

        return clienteDAO.insertar(nuevo);
    }

    public boolean actualizarCliente(int id, String nombre, String apellido, String telefono,
                                     String correo, String genero, String alergias) {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            System.err.println("❌ El nombre y el apellido son obligatorios.");
            return false;
        }

        Cliente c = new Cliente(id, nombre, apellido, telefono, correo, genero, alergias);
        return clienteDAO.actualizar(c);
    }

    public boolean eliminarCliente(int id) {
        return clienteDAO.eliminar(id);
    }

    public List<Cliente> listarClientes() {
        return clienteDAO.listarTodos();
    }

    public Cliente buscarCliente(int id) {
        return clienteDAO.buscarPorId(id);
    }
}