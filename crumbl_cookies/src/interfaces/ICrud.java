package interfaces;

import java.util.List;

/**
 * Interfaz genérica que define las operaciones básicas de un CRUD
 * (Create, Read, Update, Delete) para cualquier entidad del sistema.
 *
 * @param <T> El tipo de modelo (ej. Cliente, Empleado, Galleta, Pedido).
 */
public interface ICrud<T> {

    /**
     * Inserta un nuevo registro en la base de datos.
     * @param entidad El objeto a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    boolean insertar(T entidad);

    /**
     * Obtiene todos los registros de la tabla.
     * @return Una lista (ArrayList) con todos los objetos.
     */
    List<T> listarTodos();

    /**
     * Actualiza un registro existente.
     * @param entidad El objeto con los datos actualizados.
     * @return true si la actualización fue exitosa.
     */
    boolean actualizar(T entidad);

    /**
     * Elimina un registro por su ID.
     * @param id El identificador único del registro.
     * @return true si se eliminó correctamente.
     */
    boolean eliminar(int id);

    /**
     * Busca un registro específico por su ID.
     * @param id El identificador único.
     * @return El objeto encontrado, o null si no existe.
     */
    T buscarPorId(int id);
}