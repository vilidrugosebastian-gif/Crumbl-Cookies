package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión a la base de datos MySQL
 * del sistema CrumbCookiesPOS.
 *
 * <p>Patrón aplicado: <b>Singleton de conexión</b> (no de instancia).
 * Se exponen constantes y un método estático {@code getConexion()} que
 * devuelve un objeto {@link Connection} listo para usarse en los DAOs.</p>
 *
 * <p><b>Importante:</b> Esta clase NO cierra la conexión automáticamente.
 * Cada DAO debe cerrarla en su bloque {@code try-with-resources} o en
 * {@code finally}. Esto permite que {@code PedidoDAOImpl} maneje las
 * transacciones con {@code setAutoCommit(false)}.</p>
 *
 * @author CrumbCookies Dev Team
 * @version 1.0
 */
public class ConexionBD {

    // ============================================================
    // CONSTANTES DE CONEXIÓN (private static final -> regla del sílabo)
    // ============================================================

    /** Nombre del driver JDBC de MySQL 8.x/9.x. */
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /** URL de conexión a la base de datos. */
    private static final String URL =
            "jdbc:mysql://localhost:3306/crumbcookies_pos"
                    + "?useSSL=false"
                    + "&serverTimezone=America/Lima"
                    + "&allowPublicKeyRetrieval=true"
                    + "&characterEncoding=UTF-8";

    /** Usuario de MySQL. Por defecto en XAMPP es "root". */
    private static final String USER = "root";

    /** Contraseña de MySQL. En XAMPP por defecto está VACÍA. */
    private static final String PASSWORD = ""; // <-- CORREGIDO AQUÍ

    // ============================================================
    // BLOQUE ESTÁTICO: carga el driver una sola vez al cargar la clase
    // ============================================================

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ No se encontró el driver MySQL: " + e.getMessage());
            System.err.println("   Verifica que mysql-connector-j-9.3.0.jar esté en /lib.");
        }
    }

    /**
     * Constructor privado: evita instanciar la clase.
     * Es una utilidad estática.
     */
    private ConexionBD() {
        // No se permite instanciar.
    }

    // ============================================================
    // MÉTODO PRINCIPAL DE CONEXIÓN
    // ============================================================

    /**
     * Devuelve una nueva conexión a la base de datos MySQL.
     *
     * @return {@link Connection} activa hacia {@code crumbcookies_pos}.
     * @throws SQLException si la conexión falla.
     */
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}