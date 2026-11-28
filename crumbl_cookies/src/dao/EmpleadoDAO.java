package dao;

import interfaces.ICrud;
import modelo.Empleado;

/**
 * Interfaz DAO para la entidad Empleado.
 * Hereda las operaciones básicas de ICrud.
 */
public interface EmpleadoDAO extends ICrud<Empleado> {
    // Métodos específicos en el futuro, por ejemplo:
    // Empleado buscarPorDni(String dni);
}