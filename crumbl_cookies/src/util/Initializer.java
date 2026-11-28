package util;

import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase que inicializa el sistema: verifica la conexión y
 * crea las tablas si no existen (idempotente).
 */
public class Initializer {

    private Initializer() {
        // utilidad, no instanciable
    }

    /**
     * Arranca la BD: verifica conexión y crea tablas faltantes.
     *
     * @return {@code true} si todo quedó listo; {@code false} si hubo error.
     */
    public static boolean inicializar() {
        System.out.println("🔧 Inicializando CrumbCookiesPOS...");

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement()) {


            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS galleta (
                    id_galleta INT PRIMARY KEY AUTO_INCREMENT,
                    nombre     VARCHAR(100)  NOT NULL,
                    sabor      VARCHAR(100)  NOT NULL,
                    precio     DECIMAL(10,2) NOT NULL,
                    stock      INT           NOT NULL DEFAULT 0,
                    CONSTRAINT chk_galleta_precio CHECK (precio > 0),
                    CONSTRAINT chk_galleta_stock  CHECK (stock >= 0)
                )
                """);


            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS cliente (
                    id_cliente INT PRIMARY KEY AUTO_INCREMENT,
                    nombre     VARCHAR(100) NOT NULL,
                    apellido   VARCHAR(100) NOT NULL,
                    telefono   VARCHAR(20),
                    correo     VARCHAR(120),
                    genero     ENUM('MASCULINO','FEMENINO','OTRO') DEFAULT 'OTRO',
                    alergias   VARCHAR(255) DEFAULT 'NINGUNA'
                )
                """);


            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS empleado (
                    id_empleado INT PRIMARY KEY AUTO_INCREMENT,
                    nombre      VARCHAR(100)  NOT NULL,
                    apellido    VARCHAR(100)  NOT NULL,
                    dni         VARCHAR(15)   NOT NULL UNIQUE,
                    telefono    VARCHAR(20),
                    correo      VARCHAR(120),
                    direccion   VARCHAR(150),
                    cargo       VARCHAR(60)   NOT NULL,
                    sueldo      DECIMAL(10,2) NOT NULL,
                    CONSTRAINT chk_empleado_sueldo CHECK (sueldo > 0)
                )
                """);


            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS pedido (
                    id_pedido      INT PRIMARY KEY AUTO_INCREMENT,
                    id_cliente     INT NOT NULL,
                    id_galleta     INT NOT NULL,
                    cantidad       INT NOT NULL,
                    subtotal       DECIMAL(10,2) NOT NULL,
                    descuento      DECIMAL(10,2) NOT NULL DEFAULT 0.00,
                    total          DECIMAL(10,2) NOT NULL,
                    tipo_entrega   ENUM('TIENDA','DELIVERY') NOT NULL DEFAULT 'TIENDA',
                    direccion      VARCHAR(150),
                    costo_delivery DECIMAL(10,2) NOT NULL DEFAULT 0.00,
                    estado         ENUM('COMPLETADO','ANULADO') NOT NULL DEFAULT 'COMPLETADO',
                    fecha          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    CONSTRAINT fk_pedido_cliente FOREIGN KEY (id_cliente)
                        REFERENCES cliente(id_cliente),
                    CONSTRAINT fk_pedido_galleta FOREIGN KEY (id_galleta)
                        REFERENCES galleta(id_galleta),
                    CONSTRAINT chk_pedido_cantidad CHECK (cantidad > 0),
                    CONSTRAINT chk_pedido_delivery CHECK (costo_delivery >= 0)
                )
                """);

            System.out.println("Base de datos lista (4 tablas verificadas).");
            return true;

        } catch (SQLException e) {
            System.err.println(" Error al inicializar la BD: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }


    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBA DE CONEXIÓN Y CREACIÓN DE TABLAS ---");

        boolean exito = Initializer.inicializar();

        if (exito) {
            System.out.println("--- PRUEBA FINALIZADA CON ÉXITO ---");
        } else {
            System.out.println("--- LA PRUEBA FALLÓ. REVISA LOS ERRORES ARRIBA ---");
        }
    }

}