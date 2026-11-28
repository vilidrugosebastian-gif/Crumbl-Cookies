
package dao;

import interfaces.ICrud;
import modelo.Cliente;

/**
 * Interfaz DAO para la entidad Cliente.
 * Hereda las operaciones básicas de ICrud.
 */
public interface ClienteDAO extends ICrud<Cliente> {
    // Aquí podríamos agregar métodos específicos en el futuro,
    // por ejemplo: Cliente buscarPorCorreo(String correo);
}