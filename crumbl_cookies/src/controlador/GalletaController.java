package controlador;

import dao.GalletaDAO;
import dao.impl.GalletaDAOImpl;
import modelo.Galleta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador para la gestión de Galletas.
 * Aplica validaciones y utiliza un Map para caché rápida (Regla del sílabo).
 */
public class GalletaController {

    // Instanciamos el DAO (Patrón DAO)
    private final GalletaDAO galletaDAO;

    // Caché rápida por ID (HashMap) - Regla estricta del sílabo
    private final Map<Integer, Galleta> cacheGalletas;

    public GalletaController() {
        this.galletaDAO = new GalletaDAOImpl();
        this.cacheGalletas = new HashMap<>();
    }

    /**
     * Registra una nueva galleta validando las reglas de negocio.
     */
    public boolean registrarGalleta(String nombre, String sabor, double precio, int stock) {
        // Validaciones (Reglas de negocio)
        if (precio <= 0) {
            System.err.println("❌ El precio debe ser mayor a cero.");
            return false;
        }
        if (stock < 0) {
            System.err.println("❌ El stock no puede ser negativo.");
            return false;
        }

        Galleta nueva = new Galleta();
        nueva.setNombre(nombre);
        nueva.setSabor(sabor);
        nueva.setPrecio(precio);
        nueva.setStock(stock);

        boolean exito = galletaDAO.insertar(nueva);
        if (exito) {
            actualizarCache(); // Refrescamos la caché si se insertó bien
        }
        return exito;
    }

    /**
     * Actualiza una galleta existente.
     */
    public boolean actualizarGalleta(int id, String nombre, String sabor, double precio, int stock) {
        if (precio <= 0 || stock < 0) {
            System.err.println("❌ Precio o stock inválidos.");
            return false;
        }

        Galleta g = new Galleta(id, nombre, sabor, precio, stock);
        boolean exito = galletaDAO.actualizar(g);
        if (exito) {
            actualizarCache();
        }
        return exito;
    }

    /**
     * Elimina una galleta por su ID.
     */
    public boolean eliminarGalleta(int id) {
        boolean exito = galletaDAO.eliminar(id);
        if (exito) {
            cacheGalletas.remove(id); // La quitamos también de la caché
        }
        return exito;
    }

    /**
     * Lista todas las galletas desde la base de datos.
     */
    public List<Galleta> listarGalletas() {
        return galletaDAO.listarTodos();
    }

    /**
     * Busca una galleta por ID usando la caché (HashMap) para máxima velocidad.
     * Si no está en caché, la busca en la BD y la guarda.
     */
    public Galleta buscarGalleta(int id) {
        // 1. Intentar desde la caché
        if (cacheGalletas.containsKey(id)) {
            return cacheGalletas.get(id);
        }

        // 2. Si no está, buscar en BD y guardar en caché
        Galleta g = galletaDAO.buscarPorId(id);
        if (g != null) {
            cacheGalletas.put(g.getIdGalleta(), g);
        }
        return g;
    }

    /**
     * Método auxiliar para recargar toda la caché desde la base de datos.
     */
    public void actualizarCache() {
        cacheGalletas.clear();
        List<Galleta> lista = galletaDAO.listarTodos();
        for (Galleta g : lista) {
            cacheGalletas.put(g.getIdGalleta(), g);
        }
        System.out.println("🔄 Caché de galletas actualizada. Total: " + cacheGalletas.size());
    }
}