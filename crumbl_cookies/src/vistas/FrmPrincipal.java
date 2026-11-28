package vista;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal del sistema CrumbCookiesPOS.
 * Utiliza un JTabbedPane para organizar los módulos del sistema.
 */
public class FrmPrincipal extends JFrame {

    private JTabbedPane tabbedPane;

    public FrmPrincipal() {
        // Configuración básica de la ventana
        setTitle("🍪 CrumbCookies POS - Sistema de Gestión");
        setSize(1100, 750); // Un poco más ancha para que quepa bien la tabla de pedidos
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setLayout(new BorderLayout());

        // Inicializar el JTabbedPane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Instanciar los paneles reales
        PanelGalletas panelGalletas = new PanelGalletas();
        PanelClientes panelClientes = new PanelClientes();
        PanelEmpleados panelEmpleados = new PanelEmpleados();
        PanelPedidos panelPedidos = new PanelPedidos();

        // Agregar las pestañas al JTabbedPane (Puse Pedidos primero por ser el POS)
        tabbedPane.addTab("🛒 Pedidos (POS)", null, panelPedidos, "Punto de venta y registro de pedidos");
        tabbedPane.addTab("🍪 Galletas", null, panelGalletas, "Gestión de inventario de galletas");
        tabbedPane.addTab("👥 Clientes", null, panelClientes, "Gestión de clientes");
        tabbedPane.addTab("👔 Empleados", null, panelEmpleados, "Gestión de empleados");

        // Agregar el JTabbedPane a la ventana
        add(tabbedPane, BorderLayout.CENTER);
    }
}